package org.xtext.example.mydsl.ui.highlighting;

import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.ide.editor.syntaxcoloring.IHighlightedPositionAcceptor;
import org.eclipse.xtext.ide.editor.syntaxcoloring.ISemanticHighlightingCalculator;
import org.eclipse.xtext.nodemodel.INode;
import org.eclipse.xtext.nodemodel.util.NodeModelUtils;
import org.eclipse.xtext.resource.XtextResource;
import org.eclipse.xtext.util.CancelIndicator;

import mymetamodel.MymetamodelPackage;
import mymetamodel.SubCircuitCall;

public class MyDslSemanticHighlightingCalculator implements ISemanticHighlightingCalculator {

    @Override
    public void provideHighlightingFor(XtextResource resource, IHighlightedPositionAcceptor acceptor, CancelIndicator cancelIndicator) {
        if (resource == null || resource.getContents().isEmpty()) {
            return;
        }
        
        TreeIterator<EObject> allContents = resource.getAllContents();
        while (allContents.hasNext()) {
            if (cancelIndicator.isCanceled()) {
                return;
            }
            
            EObject obj = allContents.next();
            
            if (obj instanceof SubCircuitCall) {
                java.util.List<INode> nodes = NodeModelUtils.findNodesForFeature(
                    obj, 
                    MymetamodelPackage.Literals.SUB_CIRCUIT_CALL__TARGET_NAME
                );
                
                for (INode node : nodes) {
                    acceptor.addPosition(
                        node.getOffset(), 
                        node.getLength(), 
                        MyDslHighlightingConfiguration.SUB_CIRCUIT_CALL_ID
                    );
                }
            }
        }
    }
}