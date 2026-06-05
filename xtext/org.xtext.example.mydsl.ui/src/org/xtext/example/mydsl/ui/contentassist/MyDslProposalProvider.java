package org.xtext.example.mydsl.ui.contentassist;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.jface.text.contentassist.ICompletionProposal;
import org.eclipse.xtext.Assignment;
import org.eclipse.xtext.ui.editor.contentassist.ConfigurableCompletionProposal;
import org.eclipse.xtext.ui.editor.contentassist.ContentAssistContext;
import org.eclipse.xtext.ui.editor.contentassist.ICompletionProposalAcceptor;

import mymetamodel.Circuit;
import mymetamodel.Signal;
import mymetamodel.SubCircuit;
import mymetamodel.ConstraintBlock;

public class MyDslProposalProvider extends AbstractMyDslProposalProvider {

    @Override
    public void completeComparison_Lhs(EObject model, Assignment assignment, ContentAssistContext context, ICompletionProposalAcceptor acceptor) {
        super.completeComparison_Lhs(model, assignment, context, acceptor);
        provideSignalsFromContext(model, context, acceptor);
    }

    @Override
    public void completeComparison_Rhs(EObject model, Assignment assignment, ContentAssistContext context, ICompletionProposalAcceptor acceptor) {
        super.completeComparison_Rhs(model, assignment, context, acceptor);
        provideSignalsFromContext(model, context, acceptor);
    }

    @Override
    public void completeSubCircuitCall_TargetName(EObject model, Assignment assignment, ContentAssistContext context, ICompletionProposalAcceptor acceptor) {
        super.completeSubCircuitCall_TargetName(model, assignment, context, acceptor);
        provideSubCircuitsFromContext(model, context, acceptor);
    }

    @Override
    public void complete_ID(EObject model, org.eclipse.xtext.RuleCall ruleCall, ContentAssistContext context, ICompletionProposalAcceptor acceptor) {
        super.complete_ID(model, ruleCall, context, acceptor);

        if (getAncestorOfType(model, ConstraintBlock.class) != null) {
            provideSignalsFromContext(model, context, acceptor);
            provideSubCircuitsFromContext(model, context, acceptor);
        }
    }

    private void provideSignalsFromContext(EObject model, ContentAssistContext context, ICompletionProposalAcceptor acceptor) {
        Circuit parentCircuit = getAncestorOfType(model, Circuit.class);
        if (parentCircuit != null) {
            String prefix = context.getPrefix();
            
            for (Signal signal : parentCircuit.getSignals()) {
                String name = signal.getName();
                if (name != null && !name.isEmpty()) {
                    if (prefix == null || prefix.isEmpty() || name.toLowerCase().startsWith(prefix.toLowerCase())) {
                        ICompletionProposal proposal = createCompletionProposal(name, context);
                        
                        if (proposal instanceof ConfigurableCompletionProposal) {
                            ConfigurableCompletionProposal cp = (ConfigurableCompletionProposal) proposal;
                            cp.setSelectionStart(cp.getReplacementOffset() + name.length());
                        }
                        acceptor.accept(proposal);
                    }
                }
            }
        }
    }

    private void provideSubCircuitsFromContext(EObject model, ContentAssistContext context, ICompletionProposalAcceptor acceptor) {
        Circuit parentCircuit = getAncestorOfType(model, Circuit.class);
        if (parentCircuit != null) {
            String prefix = context.getPrefix();
            
            for (SubCircuit sub : parentCircuit.getSubCircuits()) {
                String name = sub.getName();
                if (name != null && !name.isEmpty()) {
                    if (prefix == null || prefix.isEmpty() || name.toLowerCase().startsWith(prefix.toLowerCase())) {
                        String displayString = name + "()";
                        ICompletionProposal proposal = createCompletionProposal(name, displayString, null, context);
                        
                        if (proposal instanceof ConfigurableCompletionProposal) {
                            ConfigurableCompletionProposal cp = (ConfigurableCompletionProposal) proposal;
                            cp.setSelectionStart(cp.getReplacementOffset() + name.length());
                        }
                        acceptor.accept(proposal);
                    }
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    private <T extends EObject> T getAncestorOfType(EObject model, Class<T> type) {
        EObject current = model;
        while (current != null) {
            if (type.isInstance(current)) {
                return (T) current;
            }
            current = current.eContainer();
        }
        return null;
    }
}