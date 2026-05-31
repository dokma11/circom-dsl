/**
 */
package mymetamodel;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Signal</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link mymetamodel.Signal#getVisibility <em>Visibility</em>}</li>
 *   <li>{@link mymetamodel.Signal#getDirection <em>Direction</em>}</li>
 *   <li>{@link mymetamodel.Signal#getType <em>Type</em>}</li>
 *   <li>{@link mymetamodel.Signal#getName <em>Name</em>}</li>
 *   <li>{@link mymetamodel.Signal#getCircuit <em>Circuit</em>}</li>
 *   <li>{@link mymetamodel.Signal#getBitWidth <em>Bit Width</em>}</li>
 *   <li>{@link mymetamodel.Signal#getArraySize <em>Array Size</em>}</li>
 *   <li>{@link mymetamodel.Signal#getElementType <em>Element Type</em>}</li>
 * </ul>
 *
 * @see mymetamodel.MymetamodelPackage#getSignal()
 * @model annotation="http://www.eclipse.org/emf/2002/Ecore constraints='SignalIsUsed'"
 * @generated
 */
public interface Signal extends EObject {
	/**
	 * Returns the value of the '<em><b>Visibility</b></em>' attribute.
	 * The default value is <code>"Private"</code>.
	 * The literals are from the enumeration {@link mymetamodel.EVisibility}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Visibility</em>' attribute.
	 * @see mymetamodel.EVisibility
	 * @see #setVisibility(EVisibility)
	 * @see mymetamodel.MymetamodelPackage#getSignal_Visibility()
	 * @model default="Private"
	 * @generated
	 */
	EVisibility getVisibility();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getVisibility <em>Visibility</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Visibility</em>' attribute.
	 * @see mymetamodel.EVisibility
	 * @see #getVisibility()
	 * @generated
	 */
	void setVisibility(EVisibility value);

	/**
	 * Returns the value of the '<em><b>Direction</b></em>' attribute.
	 * The literals are from the enumeration {@link mymetamodel.EDirection}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Direction</em>' attribute.
	 * @see mymetamodel.EDirection
	 * @see #setDirection(EDirection)
	 * @see mymetamodel.MymetamodelPackage#getSignal_Direction()
	 * @model
	 * @generated
	 */
	EDirection getDirection();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getDirection <em>Direction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Direction</em>' attribute.
	 * @see mymetamodel.EDirection
	 * @see #getDirection()
	 * @generated
	 */
	void setDirection(EDirection value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link mymetamodel.ESignalType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see mymetamodel.ESignalType
	 * @see #setType(ESignalType)
	 * @see mymetamodel.MymetamodelPackage#getSignal_Type()
	 * @model
	 * @generated
	 */
	ESignalType getType();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see mymetamodel.ESignalType
	 * @see #getType()
	 * @generated
	 */
	void setType(ESignalType value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see mymetamodel.MymetamodelPackage#getSignal_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Circuit</b></em>' container reference.
	 * It is bidirectional and its opposite is '{@link mymetamodel.Circuit#getSignals <em>Signals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Circuit</em>' container reference.
	 * @see #setCircuit(Circuit)
	 * @see mymetamodel.MymetamodelPackage#getSignal_Circuit()
	 * @see mymetamodel.Circuit#getSignals
	 * @model opposite="signals" required="true" transient="false"
	 * @generated
	 */
	Circuit getCircuit();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getCircuit <em>Circuit</em>}' container reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Circuit</em>' container reference.
	 * @see #getCircuit()
	 * @generated
	 */
	void setCircuit(Circuit value);

	/**
	 * Returns the value of the '<em><b>Bit Width</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bit Width</em>' attribute.
	 * @see #setBitWidth(Integer)
	 * @see mymetamodel.MymetamodelPackage#getSignal_BitWidth()
	 * @model
	 * @generated
	 */
	Integer getBitWidth();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getBitWidth <em>Bit Width</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bit Width</em>' attribute.
	 * @see #getBitWidth()
	 * @generated
	 */
	void setBitWidth(Integer value);

	/**
	 * Returns the value of the '<em><b>Array Size</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Array Size</em>' attribute.
	 * @see #setArraySize(Integer)
	 * @see mymetamodel.MymetamodelPackage#getSignal_ArraySize()
	 * @model
	 * @generated
	 */
	Integer getArraySize();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getArraySize <em>Array Size</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Array Size</em>' attribute.
	 * @see #getArraySize()
	 * @generated
	 */
	void setArraySize(Integer value);

	/**
	 * Returns the value of the '<em><b>Element Type</b></em>' attribute.
	 * The literals are from the enumeration {@link mymetamodel.ESignalType}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Element Type</em>' attribute.
	 * @see mymetamodel.ESignalType
	 * @see #setElementType(ESignalType)
	 * @see mymetamodel.MymetamodelPackage#getSignal_ElementType()
	 * @model
	 * @generated
	 */
	ESignalType getElementType();

	/**
	 * Sets the value of the '{@link mymetamodel.Signal#getElementType <em>Element Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Element Type</em>' attribute.
	 * @see mymetamodel.ESignalType
	 * @see #getElementType()
	 * @generated
	 */
	void setElementType(ESignalType value);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \n\t\t  \'BitWidth should only be set for Bits(n) or unsigned integer types.\',\n\tstatus : Boolean = \n\t\t    not self.BitWidth.oclIsUndefined() implies \n\t\t    (self.Type = ESignalType::Bits or\n\t\t     self.Type = ESignalType::u8  or self.Type = ESignalType::u16 or\n\t\t     self.Type = ESignalType::u32 or self.Type = ESignalType::u64 or\n\t\t     self.Type = ESignalType::u128)\n}.status'"
	 * @generated
	 */
	boolean BitWidthOnlyForBitsOrUnsignedType(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'This name is a Circom reserved keyword and cannot be used as a signal name.\',\n\tstatus : Boolean = \n\t        let reserved : Set(String) = Set{\n\t            \'signal\', \'input\', \'output\', \'public\', \'template\', \'component\', \n\t            \'parallel\', \'var\', \'if\', \'else\', \'for\', \'while\', \'return\', \n\t            \'include\', \'main\', \'assert\', \'log\'\n\t        } in reserved-&gt;excludes(self.Name)\n}.status'"
	 * @generated
	 */
	boolean NoReservedKeywords(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Bits(n) type requires bitWidth to be specified and positive.\',\n\tstatus : Boolean = \n\t\t    (self.Type = ESignalType::Bits) implies (not self.BitWidth.oclIsUndefined() and self.BitWidth &gt; 0)\n}.status'"
	 * @generated
	 */
	boolean BitWidthRequiredForBits(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'This signal name cannot be the same as the Circuit name.\',\n\tstatus : Boolean = \n\t        self.Name &lt;&gt; self.circuit.Name\n}.status'"
	 * @generated
	 */
	boolean NoNamespaceCollision(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Array(T,n) requires both size and element type.\',\n\tstatus : Boolean = \n\t\t    (self.Type = ESignalType::Array) implies (not self.ArraySize.oclIsUndefined() and \n\t\t     self.ArraySize &gt; 0 and not self.ElementType.oclIsUndefined())\n}.status'"
	 * @generated
	 */
	boolean ArrayRequiresSizeAndElementType(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'ArraySize should only be set for Array(T,n) type signals.\',\n\tstatus : Boolean = \n\t\t    (self.ArraySize.oclIsUndefined() = false) implies (self.Type = ESignalType::Array)\n}.status'"
	 * @generated
	 */
	boolean ArraySizeOnlyForArrayType(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Intermediate signals are internal wires and must be private.\',\n\tstatus : Boolean = \n\t\t\t(self.Direction = EDirection::Intermediate) implies (self.Visibility = EVisibility::Private)\n}.status'"
	 * @generated
	 */
	boolean IntermediateMustBePrivate(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Output signals must be public to be visible to the verifier.\',\n\tstatus : Boolean = \n\t\t\t(self.Direction = EDirection::Output) implies (self.Visibility = EVisibility::Public)\n}.status'"
	 * @generated
	 */
	boolean OutputMustBePublic(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Signals with no specified direction are treated as private witnesses.\',\n\tstatus : Boolean = \n    \t\tself.Direction.oclIsUndefined() implies self.Visibility = EVisibility::Private\n}.status'"
	 * @generated
	 */
	boolean UndefinedDirectionIsPrivate(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \n\t\t  \'BitWidth must match the declared type.\',\n\tstatus : Boolean = \n\t\t    (self.Type = ESignalType::u8   implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 8))   and\n\t\t    (self.Type = ESignalType::u16  implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 16))  and\n\t\t    (self.Type = ESignalType::u32  implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 32))  and\n\t\t    (self.Type = ESignalType::u64  implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 64))  and\n\t\t    (self.Type = ESignalType::u128 implies (not self.BitWidth.oclIsUndefined() and self.BitWidth = 128)) and\n\t\t    (self.Type = ESignalType::Bits implies (not self.BitWidth.oclIsUndefined() and self.BitWidth &gt; 0))\n}.status'"
	 * @generated
	 */
	boolean BitWidthMatchesUnsignedType(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Each signal must have a non-empty name to be valid.\',\n\tstatus : Boolean = \n    \t\tnot self.Name.oclIsUndefined() and self.Name.size() &gt; 0\n}.status'"
	 * @generated
	 */
	boolean NameIsSet(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Nested arrays are not supported.\',\n\tstatus : Boolean = \n    \t\t(self.Type = ESignalType::Array) implies (not self.ElementType.oclIsUndefined() and self.ElementType &lt;&gt; ESignalType::Array)\n}.status'"
	 * @generated
	 */
	boolean ArrayElementTypeCannotBeArray(DiagnosticChain diagnostics, Map<Object, Object> context);

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @model annotation="http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot body='Tuple {\n\tmessage : String = \'Signal is declared but never referenced in any constraint.\',\n\tstatus : Boolean = \n\t\t    self.Direction = EDirection::Output or\n\t\t    (let inComparison = self.circuit.constraintBlock.comparisons\n\t\t        -&gt;exists(c | c.Lhs = self.Name or c.Rhs = self.Name) in\n\t\t    let inLetBinding = self.circuit.constraintBlock.letBindings\n\t\t        -&gt;exists(l | l.Value = self.Name or l.Name = self.Name) in\n\t\t    let inMux = self.circuit.constraintBlock.muxExpressions\n\t\t        -&gt;exists(m | m.Condition = self.Name or \n\t\t                     m.TrueBranch = self.Name or \n\t\t                     m.FalseBranch = self.Name) in\n\t\t    inComparison or inLetBinding or inMux)\n}.status'"
	 * @generated
	 */
	boolean SignalIsUsed(DiagnosticChain diagnostics, Map<Object, Object> context);

} // Signal
