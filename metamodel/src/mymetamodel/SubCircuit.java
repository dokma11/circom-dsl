/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Sub Circuit</b></em>'.
 * <!-- end-user-doc -->
 *
 *
 * @see mymetamodel.MymetamodelPackage#getSubCircuit()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='NoIndirectRecursion'"
 * @generated
 */
public interface SubCircuit extends Circuit {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Sub-circuits cannot define nested sub-circuits.\',\n\tstatus : Boolean = \n\t\t\tself.subCircuits-&gt;isEmpty()\n}.status'"
	 * @generated
	 */
	boolean SubCircuitCannotContainSubCircuits(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'A sub-circuit cannot call itself recursively.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.subCircuitCalls-&gt;forAll(call | \n\t\t        call.TargetName &lt;&gt; self.Name)\n}.status'"
	 * @generated
	 */
	boolean SubCircuitCannotCallItself(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Circular sub-circuit references are forbidden.\',\n\tstatus : Boolean = \n\t\t    self.subCircuits-&gt;forAll(s | s.subCircuits-&gt;forAll(ss | ss &lt;&gt; self))\n}.status'"
	 * @generated
	 */
	boolean NoMutualRecursion(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Indirect recursive sub-circuit calls are forbidden.\',\n\tstatus : Boolean = \n\t\t    self.constraintBlock.subCircuitCalls-&gt;forAll(call |\n\t\t        let target = Circuit.allInstances()\n\t\t            -&gt;select(c | not c.oclIsKindOf(SubCircuit))\n\t\t            -&gt;collect(root | root.subCircuits)\n\t\t            -&gt;flatten()\n\t\t            -&gt;any(s | s.Name = call.TargetName) in\n\t\t        not target.oclIsUndefined() implies\n\t\t        target.constraintBlock.subCircuitCalls-&gt;forAll(nestedCall |\n\t\t            nestedCall.TargetName &lt;&gt; self.Name))\n}.status'"
	 * @generated
	 */
	boolean NoIndirectRecursion(DiagnosticChain diagnostics, Map<Object, Object> context);

} // SubCircuit
