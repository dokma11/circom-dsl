package org.xtext.example.mydsl.ui.highlighting;

import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.RGB;
import org.eclipse.xtext.ui.editor.syntaxcoloring.DefaultHighlightingConfiguration;
import org.eclipse.xtext.ui.editor.syntaxcoloring.IHighlightingConfigurationAcceptor;
import org.eclipse.xtext.ui.editor.utils.TextStyle;

public class MyDslHighlightingConfiguration extends DefaultHighlightingConfiguration {
    
    public static final String SUB_CIRCUIT_CALL_ID = "subcircuit_call_style";

    @Override
    public void configure(IHighlightingConfigurationAcceptor acceptor) {
        super.configure(acceptor);
        acceptor.acceptDefaultHighlighting(SUB_CIRCUIT_CALL_ID, "Subcircuit Call Reference", subCircuitCallTextStyle());
    }

    public TextStyle subCircuitCallTextStyle() {
        TextStyle textStyle = new TextStyle();
        textStyle.setColor(new RGB(127, 0, 85));
        textStyle.setStyle(SWT.BOLD); 
        return textStyle;
    }
}
