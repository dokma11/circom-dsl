/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /metamodel/model/My.ecore
 * using:
 *   /metamodel/model/My.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package mymetamodel;

import java.lang.String;
// import mymetamodel.MymetamodelPackage;
// import mymetamodel.MymetamodelTables;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.EnumerationLiteralId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.RootPackageId;
import org.eclipse.ocl.pivot.ids.TuplePartId;
import org.eclipse.ocl.pivot.ids.TupleTypeId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
import org.eclipse.ocl.pivot.values.SetValue;

/**
 * MymetamodelTables provides the dispatch tables for the mymetamodel for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class MymetamodelTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(MymetamodelPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ RootPackageId PACKid_$metamodel$ = IdManager.getRootPackageId("$metamodel$");
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_mymetamodel1 = IdManager.getNsURIPackageId("mymetamodel1", null, MymetamodelPackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Annotation = MymetamodelTables.PACKid_mymetamodel1.getClassId("Annotation", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Circuit = MymetamodelTables.PACKid_mymetamodel1.getClassId("Circuit", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Class = MymetamodelTables.PACKid_$metamodel$.getClassId("Class", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Comparison = MymetamodelTables.PACKid_mymetamodel1.getClassId("Comparison", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_ConstraintBlock = MymetamodelTables.PACKid_mymetamodel1.getClassId("ConstraintBlock", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_LetBinding = MymetamodelTables.PACKid_mymetamodel1.getClassId("LetBinding", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_MuxExpression = MymetamodelTables.PACKid_mymetamodel1.getClassId("MuxExpression", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Signal = MymetamodelTables.PACKid_mymetamodel1.getClassId("Signal", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_SubCircuit = MymetamodelTables.PACKid_mymetamodel1.getClassId("SubCircuit", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_SubCircuitCall = MymetamodelTables.PACKid_mymetamodel1.getClassId("SubCircuitCall", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_UnsafeBlock = MymetamodelTables.PACKid_mymetamodel1.getClassId("UnsafeBlock", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EIntegerObject = MymetamodelTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EIntegerObject", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_EComparisonOperation = MymetamodelTables.PACKid_mymetamodel1.getEnumerationId("EComparisonOperation");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_ECurve = MymetamodelTables.PACKid_mymetamodel1.getEnumerationId("ECurve");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_EDirection = MymetamodelTables.PACKid_mymetamodel1.getEnumerationId("EDirection");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_EHashFunction = MymetamodelTables.PACKid_mymetamodel1.getEnumerationId("EHashFunction");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_ESignalType = MymetamodelTables.PACKid_mymetamodel1.getEnumerationId("ESignalType");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_EVisibility = MymetamodelTables.PACKid_mymetamodel1.getEnumerationId("EVisibility");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1 = ValueUtil.integerValueOf("1");
	public static final /*@NonInvalid*/ IntegerValue INT_128 = ValueUtil.integerValueOf("128");
	public static final /*@NonInvalid*/ IntegerValue INT_16 = ValueUtil.integerValueOf("16");
	public static final /*@NonInvalid*/ IntegerValue INT_32 = ValueUtil.integerValueOf("32");
	public static final /*@NonInvalid*/ IntegerValue INT_64 = ValueUtil.integerValueOf("64");
	public static final /*@NonInvalid*/ IntegerValue INT_8 = ValueUtil.integerValueOf("8");
	public static final /*@NonInvalid*/ TuplePartId PARTid_ = IdManager.getTuplePartId(0, "message", TypeId.STRING);
	public static final /*@NonInvalid*/ TuplePartId PARTid__0 = IdManager.getTuplePartId(1, "status", TypeId.BOOLEAN);
	public static final /*@NonInvalid*/ CollectionTypeId SET_PRIMid_String = TypeId.SET.getSpecializedId(TypeId.STRING);
	public static final /*@NonInvalid*/ String STR_A_32_circuit_s_template_32_cannot_32_instantiate_32_itself_32_o_recursion_32_is_32_forbi = "A circuit/template cannot instantiate itself (recursion is forbidden).";
	public static final /*@NonInvalid*/ String STR_A_32_reason_32_must_32_be_32_provided_32_for_32_using_32_an_32_Unsafe_32_block = "A reason must be provided for using an Unsafe block.";
	public static final /*@NonInvalid*/ String STR_A_32_sub_m_circuit_32_cannot_32_call_32_itself_32_recursively = "A sub-circuit cannot call itself recursively.";
	public static final /*@NonInvalid*/ String STR_An_32_annotation_32_must_32_specify_32_at_32_least_32_a_32_Curve_32_or_32_a_32_HashFunction = "An annotation must specify at least a Curve or a HashFunction.";
	public static final /*@NonInvalid*/ String STR_ArraySize_32_should_32_only_32_be_32_set_32_for_32_Array_o_T_44_n_e_32_type_32_signals = "ArraySize should only be set for Array(T,n) type signals.";
	public static final /*@NonInvalid*/ String STR_Array_o_T_44_n_e_32_requires_32_both_32_size_32_and_32_element_32_type = "Array(T,n) requires both size and element type.";
	public static final /*@NonInvalid*/ String STR_BitWidth_32_should_32_only_32_be_32_set_32_for_32_Bits_o_n_e_32_or_32_unsigned_32_integer_32_type = "BitWidth should only be set for Bits(n) or unsigned integer types.";
	public static final /*@NonInvalid*/ String STR_Bits_o_n_e_32_type_32_requires_32_bitWidth_32_to_32_be_32_specified_32_and_32_positive = "Bits(n) type requires bitWidth to be specified and positive.";
	public static final /*@NonInvalid*/ String STR_Called_32_sub_m_circuit_32_does_32_not_32_exist_32_in_32_this_32_circuit = "Called sub-circuit does not exist in this circuit.";
	public static final /*@NonInvalid*/ String STR_Circuit_32_must_32_have_32_a_32_non_m_empty_32_name = "Circuit must have a non-empty name.";
	public static final /*@NonInvalid*/ String STR_Circular_32_sub_m_circuit_32_references_32_are_32_forbidden = "Circular sub-circuit references are forbidden.";
	public static final /*@NonInvalid*/ String STR_Comparison_32_must_32_have_32_a_32_left_m_hand_32_side = "Comparison must have a left-hand side.";
	public static final /*@NonInvalid*/ String STR_Comparison_32_must_32_have_32_a_32_right_m_hand_32_side = "Comparison must have a right-hand side.";
	public static final /*@NonInvalid*/ String STR_Comparison_32_must_32_have_32_an_32_operation_32_specified = "Comparison must have an operation specified.";
	public static final /*@NonInvalid*/ String STR_ConstraintBlock_32_must_32_contain_32_at_32_least_32_one_32_statement = "ConstraintBlock must contain at least one statement.";
	public static final /*@NonInvalid*/ String STR_Each_32_signal_32_must_32_have_32_a_32_non_m_empty_32_name_32_to_32_be_32_valid = "Each signal must have a non-empty name to be valid.";
	public static final /*@NonInvalid*/ String STR_Every_32_circuit_32_must_32_have_32_a_32_ConstraintBlock = "Every circuit must have a ConstraintBlock.";
	public static final /*@NonInvalid*/ String STR_If_32_specified_44_32_BitWidth_32_must_32_match_32_the_32_declared_32_type = "If specified, BitWidth must match the declared type.";
	public static final /*@NonInvalid*/ String STR_Incompatible_32_types_c_32_cannot_32_compare_32_signals_32_of_32_different_32_bit_m_widt = "Incompatible types: cannot compare signals of different bit-widths or types.";
	public static final /*@NonInvalid*/ String STR_Indirect_32_recursive_32_sub_m_circuit_32_calls_32_are_32_forbidden = "Indirect recursive sub-circuit calls are forbidden.";
	public static final /*@NonInvalid*/ String STR_Intermediate_32_signals_32_are_32_internal_32_wires_32_and_32_must_32_be_32_private = "Intermediate signals are internal wires and must be private.";
	public static final /*@NonInvalid*/ String STR_LetBinding_32_must_32_have_32_a_32_non_m_empty_32_name = "LetBinding must have a non-empty name.";
	public static final /*@NonInvalid*/ String STR_LetBinding_32_must_32_have_32_a_32_value_32_expression = "LetBinding must have a value expression.";
	public static final /*@NonInvalid*/ String STR_Mux_32_branches_32_are_32_identical_44_32_making_32_the_32_logic_32_redundant = "Mux branches are identical, making the logic redundant.";
	public static final /*@NonInvalid*/ String STR_Mux_32_branches_32_must_32_be_32_specified = "Mux branches must be specified.";
	public static final /*@NonInvalid*/ String STR_Mux_32_condition_32_must_32_be_32_specified = "Mux condition must be specified.";
	public static final /*@NonInvalid*/ String STR_Mux_32_condition_32_must_32_reference_32_a_32_boolean_m_typed_32_signal = "Mux condition must reference a boolean-typed signal.";
	public static final /*@NonInvalid*/ String STR_Nested_32_arrays_32_are_32_not_32_supported = "Nested arrays are not supported.";
	public static final /*@NonInvalid*/ String STR_One_32_or_32_both_32_Mux_32_branches_32_refer_32_to_32_non_m_existent_32_signals = "One or both Mux branches refer to non-existent signals.";
	public static final /*@NonInvalid*/ String STR_Only_32_one_32_UnsafeBlock_32_is_32_permitted_32_per_32_ConstraintBlock_32_to_32_enforce = "Only one UnsafeBlock is permitted per ConstraintBlock to enforce auditability.";
	public static final /*@NonInvalid*/ String STR_Ordering_32_comparisons_32_require_32_non_m_Field_32_type = "Ordering comparisons require non-Field type.";
	public static final /*@NonInvalid*/ String STR_Output_32_signals_32_must_32_be_32_public_32_to_32_be_32_visible_32_to_32_the_32_verifier = "Output signals must be public to be visible to the verifier.";
	public static final /*@NonInvalid*/ String STR_SHA256_32_is_32_not_32_compatible_32_with_32_bls12_381_32_curve_32_due_32_to_32_circuit_32_siz = "SHA256 is not compatible with bls12_381 curve due to circuit size constraints.";
	public static final /*@NonInvalid*/ String STR_Signal_32_is_32_declared_32_but_32_never_32_referenced_32_in_32_any_32_constraint = "Signal is declared but never referenced in any constraint.";
	public static final /*@NonInvalid*/ String STR_Signals_32_with_32_no_32_specified_32_direction_32_are_32_treated_32_as_32_private_32_witne = "Signals with no specified direction are treated as private witnesses.";
	public static final /*@NonInvalid*/ String STR_SubCircuitCall_32_must_32_specify_32_a_32_target_32_name = "SubCircuitCall must specify a target name.";
	public static final /*@NonInvalid*/ String STR_Sub_m_circuits_32_cannot_32_define_32_nested_32_sub_m_circuits = "Sub-circuits cannot define nested sub-circuits.";
	public static final /*@NonInvalid*/ String STR_The_32_Left_m_Hand_32_Side_32_name_32_does_32_not_32_match_32_any_32_declared_32_signal = "The Left-Hand Side name does not match any declared signal.";
	public static final /*@NonInvalid*/ String STR_The_32_Right_m_Hand_32_Side_32_does_32_not_32_match_32_any_32_declared_32_signal = "The Right-Hand Side does not match any declared signal.";
	public static final /*@NonInvalid*/ String STR_The_32_circuit_32_name_32_is_32_a_32_reserved_32_Circom_32_keyword = "The circuit name is a reserved Circom keyword.";
	public static final /*@NonInvalid*/ String STR_The_32_model_32_must_32_contain_32_at_32_least_32_one_32_root_32_circuit_32_definition = "The model must contain at least one root circuit definition.";
	public static final /*@NonInvalid*/ String STR_The_32_variable_32_name_32_is_32_a_32_reserved_32_keyword = "The variable name is a reserved keyword.";
	public static final /*@NonInvalid*/ String STR_The_32_variable_32_name_32_is_32_already_32_used_32_by_32_a_32_signal_32_in_32_this_32_circuit = "The variable name is already used by a signal in this circuit.";
	public static final /*@NonInvalid*/ String STR_This_32_name_32_has_32_already_32_been_32_used_32_by_32_another_32_signal_32_in_32_this_32_circui = "This name has already been used by another signal in this circuit.";
	public static final /*@NonInvalid*/ String STR_This_32_name_32_is_32_a_32_Circom_32_reserved_32_keyword_32_and_32_cannot_32_be_32_used_32_as_32_a_32_s = "This name is a Circom reserved keyword and cannot be used as a signal name.";
	public static final /*@NonInvalid*/ String STR_This_32_signal_32_name_32_cannot_32_be_32_the_32_same_32_as_32_the_32_Circuit_32_name = "This signal name cannot be the same as the Circuit name.";
	public static final /*@NonInvalid*/ String STR_Two_32_LetBindings_32_cannot_32_share_32_the_32_same_32_name_32_in_32_the_32_same_32_block = "Two LetBindings cannot share the same name in the same block.";
	public static final /*@NonInvalid*/ String STR_Two_32_circuits_32_cannot_32_share_32_the_32_same_32_name_32_in_32_the_32_same_32_model = "Two circuits cannot share the same name in the same model.";
	public static final /*@NonInvalid*/ String STR__91_0_m_9_93_p = "[0-9]+";
	public static final /*@NonInvalid*/ String STR_assert = "assert";
	public static final /*@NonInvalid*/ String STR_component = "component";
	public static final /*@NonInvalid*/ String STR_else = "else";
	public static final /*@NonInvalid*/ String STR_for = "for";
	public static final /*@NonInvalid*/ String STR_if = "if";
	public static final /*@NonInvalid*/ String STR_include = "include";
	public static final /*@NonInvalid*/ String STR_input = "input";
	public static final /*@NonInvalid*/ String STR_log = "log";
	public static final /*@NonInvalid*/ String STR_main = "main";
	public static final /*@NonInvalid*/ String STR_output = "output";
	public static final /*@NonInvalid*/ String STR_parallel = "parallel";
	public static final /*@NonInvalid*/ String STR_public = "public";
	public static final /*@NonInvalid*/ String STR_return = "return";
	public static final /*@NonInvalid*/ String STR_signal = "signal";
	public static final /*@NonInvalid*/ String STR_template = "template";
	public static final /*@NonInvalid*/ String STR_var = "var";
	public static final /*@NonInvalid*/ String STR_while = "while";
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_SubCircuit = TypeId.BAG.getSpecializedId(MymetamodelTables.CLSSid_SubCircuit);
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Array = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("Array");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Bits = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("Bits");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Boolean = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("Boolean");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Field = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("Field");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Intermediate = MymetamodelTables.ENUMid_EDirection.getEnumerationLiteralId("Intermediate");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Output = MymetamodelTables.ENUMid_EDirection.getEnumerationLiteralId("Output");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Private = MymetamodelTables.ENUMid_EVisibility.getEnumerationLiteralId("Private");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_Public = MymetamodelTables.ENUMid_EVisibility.getEnumerationLiteralId("Public");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_SHA256 = MymetamodelTables.ENUMid_EHashFunction.getEnumerationLiteralId("SHA256");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_bls12_381 = MymetamodelTables.ENUMid_ECurve.getEnumerationLiteralId("bls12_381");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_eq = MymetamodelTables.ENUMid_EComparisonOperation.getEnumerationLiteralId("eq");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_u128 = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("u128");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_u16 = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("u16");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_u32 = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("u32");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_u64 = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("u64");
	public static final /*@NonInvalid*/ EnumerationLiteralId ELITid_u8 = MymetamodelTables.ENUMid_ESignalType.getEnumerationLiteralId("u8");
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Annotation = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_Annotation);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Comparison = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_Comparison);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_LetBinding = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_LetBinding);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_MuxExpression = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_MuxExpression);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Signal = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_Signal);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_SubCircuit = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_SubCircuit);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_SubCircuitCall = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_SubCircuitCall);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_UnsafeBlock = TypeId.ORDERED_SET.getSpecializedId(MymetamodelTables.CLSSid_UnsafeBlock);
	public static final /*@NonInvalid*/ CollectionTypeId SEQ_ENUMid_ECurve = TypeId.SEQUENCE.getSpecializedId(MymetamodelTables.ENUMid_ECurve);
	public static final /*@NonInvalid*/ CollectionTypeId SEQ_ENUMid_EHashFunction = TypeId.SEQUENCE.getSpecializedId(MymetamodelTables.ENUMid_EHashFunction);
	public static final /*@NonInvalid*/ CollectionTypeId SET_CLSSid_Circuit = TypeId.SET.getSpecializedId(MymetamodelTables.CLSSid_Circuit);
	public static final /*@NonInvalid*/ CollectionTypeId SET_CLSSid_SubCircuit = TypeId.SET.getSpecializedId(MymetamodelTables.CLSSid_SubCircuit);
	public static final /*@NonInvalid*/ TupleTypeId TUPLid_ = IdManager.getTupleTypeId("Tuple", MymetamodelTables.PARTid_, MymetamodelTables.PARTid__0);
	public static final /*@NonInvalid*/ SetValue reserved_0 = ValueUtil.createSetOfEach(MymetamodelTables.SET_PRIMid_String, MymetamodelTables.STR_signal, MymetamodelTables.STR_input, MymetamodelTables.STR_output, MymetamodelTables.STR_public, MymetamodelTables.STR_template, MymetamodelTables.STR_component, MymetamodelTables.STR_parallel, MymetamodelTables.STR_var, MymetamodelTables.STR_if, MymetamodelTables.STR_else, MymetamodelTables.STR_for, MymetamodelTables.STR_while, MymetamodelTables.STR_return, MymetamodelTables.STR_include, MymetamodelTables.STR_main, MymetamodelTables.STR_assert, MymetamodelTables.STR_log);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			MymetamodelTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorType _Annotation = new EcoreExecutorType(MymetamodelPackage.Literals.ANNOTATION, PACKAGE, 0);
		public static final EcoreExecutorType _Circuit = new EcoreExecutorType(MymetamodelPackage.Literals.CIRCUIT, PACKAGE, 0);
		public static final EcoreExecutorType _Comparison = new EcoreExecutorType(MymetamodelPackage.Literals.COMPARISON, PACKAGE, 0);
		public static final EcoreExecutorType _ConstraintBlock = new EcoreExecutorType(MymetamodelPackage.Literals.CONSTRAINT_BLOCK, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _EComparisonOperation = new EcoreExecutorEnumeration(MymetamodelPackage.Literals.ECOMPARISON_OPERATION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _ECurve = new EcoreExecutorEnumeration(MymetamodelPackage.Literals.ECURVE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _EDirection = new EcoreExecutorEnumeration(MymetamodelPackage.Literals.EDIRECTION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _EHashFunction = new EcoreExecutorEnumeration(MymetamodelPackage.Literals.EHASH_FUNCTION, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _ESignalType = new EcoreExecutorEnumeration(MymetamodelPackage.Literals.ESIGNAL_TYPE, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _EVisibility = new EcoreExecutorEnumeration(MymetamodelPackage.Literals.EVISIBILITY, PACKAGE, 0);
		public static final EcoreExecutorType _LetBinding = new EcoreExecutorType(MymetamodelPackage.Literals.LET_BINDING, PACKAGE, 0);
		public static final EcoreExecutorType _MuxExpression = new EcoreExecutorType(MymetamodelPackage.Literals.MUX_EXPRESSION, PACKAGE, 0);
		public static final EcoreExecutorType _Signal = new EcoreExecutorType(MymetamodelPackage.Literals.SIGNAL, PACKAGE, 0);
		public static final EcoreExecutorType _SubCircuit = new EcoreExecutorType(MymetamodelPackage.Literals.SUB_CIRCUIT, PACKAGE, 0);
		public static final EcoreExecutorType _SubCircuitCall = new EcoreExecutorType(MymetamodelPackage.Literals.SUB_CIRCUIT_CALL, PACKAGE, 0);
		public static final EcoreExecutorType _UnsafeBlock = new EcoreExecutorType(MymetamodelPackage.Literals.UNSAFE_BLOCK, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Annotation,
			_Circuit,
			_Comparison,
			_ConstraintBlock,
			_EComparisonOperation,
			_ECurve,
			_EDirection,
			_EHashFunction,
			_ESignalType,
			_EVisibility,
			_LetBinding,
			_MuxExpression,
			_Signal,
			_SubCircuit,
			_SubCircuitCall,
			_UnsafeBlock
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Annotation__Annotation = new ExecutorFragment(Types._Annotation, MymetamodelTables.Types._Annotation);
		private static final ExecutorFragment _Annotation__OclAny = new ExecutorFragment(Types._Annotation, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Annotation__OclElement = new ExecutorFragment(Types._Annotation, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Circuit__Circuit = new ExecutorFragment(Types._Circuit, MymetamodelTables.Types._Circuit);
		private static final ExecutorFragment _Circuit__OclAny = new ExecutorFragment(Types._Circuit, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Circuit__OclElement = new ExecutorFragment(Types._Circuit, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Comparison__Comparison = new ExecutorFragment(Types._Comparison, MymetamodelTables.Types._Comparison);
		private static final ExecutorFragment _Comparison__OclAny = new ExecutorFragment(Types._Comparison, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Comparison__OclElement = new ExecutorFragment(Types._Comparison, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _ConstraintBlock__ConstraintBlock = new ExecutorFragment(Types._ConstraintBlock, MymetamodelTables.Types._ConstraintBlock);
		private static final ExecutorFragment _ConstraintBlock__OclAny = new ExecutorFragment(Types._ConstraintBlock, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ConstraintBlock__OclElement = new ExecutorFragment(Types._ConstraintBlock, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _EComparisonOperation__EComparisonOperation = new ExecutorFragment(Types._EComparisonOperation, MymetamodelTables.Types._EComparisonOperation);
		private static final ExecutorFragment _EComparisonOperation__OclAny = new ExecutorFragment(Types._EComparisonOperation, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _EComparisonOperation__OclElement = new ExecutorFragment(Types._EComparisonOperation, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _EComparisonOperation__OclEnumeration = new ExecutorFragment(Types._EComparisonOperation, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _EComparisonOperation__OclType = new ExecutorFragment(Types._EComparisonOperation, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _ECurve__ECurve = new ExecutorFragment(Types._ECurve, MymetamodelTables.Types._ECurve);
		private static final ExecutorFragment _ECurve__OclAny = new ExecutorFragment(Types._ECurve, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ECurve__OclElement = new ExecutorFragment(Types._ECurve, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _ECurve__OclEnumeration = new ExecutorFragment(Types._ECurve, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _ECurve__OclType = new ExecutorFragment(Types._ECurve, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _EDirection__EDirection = new ExecutorFragment(Types._EDirection, MymetamodelTables.Types._EDirection);
		private static final ExecutorFragment _EDirection__OclAny = new ExecutorFragment(Types._EDirection, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _EDirection__OclElement = new ExecutorFragment(Types._EDirection, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _EDirection__OclEnumeration = new ExecutorFragment(Types._EDirection, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _EDirection__OclType = new ExecutorFragment(Types._EDirection, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _EHashFunction__EHashFunction = new ExecutorFragment(Types._EHashFunction, MymetamodelTables.Types._EHashFunction);
		private static final ExecutorFragment _EHashFunction__OclAny = new ExecutorFragment(Types._EHashFunction, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _EHashFunction__OclElement = new ExecutorFragment(Types._EHashFunction, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _EHashFunction__OclEnumeration = new ExecutorFragment(Types._EHashFunction, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _EHashFunction__OclType = new ExecutorFragment(Types._EHashFunction, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _ESignalType__ESignalType = new ExecutorFragment(Types._ESignalType, MymetamodelTables.Types._ESignalType);
		private static final ExecutorFragment _ESignalType__OclAny = new ExecutorFragment(Types._ESignalType, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _ESignalType__OclElement = new ExecutorFragment(Types._ESignalType, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _ESignalType__OclEnumeration = new ExecutorFragment(Types._ESignalType, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _ESignalType__OclType = new ExecutorFragment(Types._ESignalType, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _EVisibility__EVisibility = new ExecutorFragment(Types._EVisibility, MymetamodelTables.Types._EVisibility);
		private static final ExecutorFragment _EVisibility__OclAny = new ExecutorFragment(Types._EVisibility, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _EVisibility__OclElement = new ExecutorFragment(Types._EVisibility, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _EVisibility__OclEnumeration = new ExecutorFragment(Types._EVisibility, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _EVisibility__OclType = new ExecutorFragment(Types._EVisibility, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _LetBinding__LetBinding = new ExecutorFragment(Types._LetBinding, MymetamodelTables.Types._LetBinding);
		private static final ExecutorFragment _LetBinding__OclAny = new ExecutorFragment(Types._LetBinding, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _LetBinding__OclElement = new ExecutorFragment(Types._LetBinding, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _MuxExpression__MuxExpression = new ExecutorFragment(Types._MuxExpression, MymetamodelTables.Types._MuxExpression);
		private static final ExecutorFragment _MuxExpression__OclAny = new ExecutorFragment(Types._MuxExpression, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _MuxExpression__OclElement = new ExecutorFragment(Types._MuxExpression, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Signal__OclAny = new ExecutorFragment(Types._Signal, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Signal__OclElement = new ExecutorFragment(Types._Signal, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Signal__Signal = new ExecutorFragment(Types._Signal, MymetamodelTables.Types._Signal);

		private static final ExecutorFragment _SubCircuit__Circuit = new ExecutorFragment(Types._SubCircuit, MymetamodelTables.Types._Circuit);
		private static final ExecutorFragment _SubCircuit__OclAny = new ExecutorFragment(Types._SubCircuit, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SubCircuit__OclElement = new ExecutorFragment(Types._SubCircuit, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SubCircuit__SubCircuit = new ExecutorFragment(Types._SubCircuit, MymetamodelTables.Types._SubCircuit);

		private static final ExecutorFragment _SubCircuitCall__OclAny = new ExecutorFragment(Types._SubCircuitCall, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _SubCircuitCall__OclElement = new ExecutorFragment(Types._SubCircuitCall, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _SubCircuitCall__SubCircuitCall = new ExecutorFragment(Types._SubCircuitCall, MymetamodelTables.Types._SubCircuitCall);

		private static final ExecutorFragment _UnsafeBlock__OclAny = new ExecutorFragment(Types._UnsafeBlock, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _UnsafeBlock__OclElement = new ExecutorFragment(Types._UnsafeBlock, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _UnsafeBlock__UnsafeBlock = new ExecutorFragment(Types._UnsafeBlock, MymetamodelTables.Types._UnsafeBlock);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}


		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}

		public static final ExecutorProperty _Annotation__Curve = new EcoreExecutorProperty(MymetamodelPackage.Literals.ANNOTATION__CURVE, Types._Annotation, 0);
		public static final ExecutorProperty _Annotation__HashFunction = new EcoreExecutorProperty(MymetamodelPackage.Literals.ANNOTATION__HASH_FUNCTION, Types._Annotation, 1);
		public static final ExecutorProperty _Annotation__circuit = new EcoreExecutorProperty(MymetamodelPackage.Literals.ANNOTATION__CIRCUIT, Types._Annotation, 2);

		public static final ExecutorProperty _Circuit__Name = new EcoreExecutorProperty(MymetamodelPackage.Literals.CIRCUIT__NAME, Types._Circuit, 0);
		public static final ExecutorProperty _Circuit__annotations = new EcoreExecutorProperty(MymetamodelPackage.Literals.CIRCUIT__ANNOTATIONS, Types._Circuit, 1);
		public static final ExecutorProperty _Circuit__constraintBlock = new EcoreExecutorProperty(MymetamodelPackage.Literals.CIRCUIT__CONSTRAINT_BLOCK, Types._Circuit, 2);
		public static final ExecutorProperty _Circuit__signals = new EcoreExecutorProperty(MymetamodelPackage.Literals.CIRCUIT__SIGNALS, Types._Circuit, 3);
		public static final ExecutorProperty _Circuit__subCircuits = new EcoreExecutorProperty(MymetamodelPackage.Literals.CIRCUIT__SUB_CIRCUITS, Types._Circuit, 4);

		public static final ExecutorProperty _Comparison__Lhs = new EcoreExecutorProperty(MymetamodelPackage.Literals.COMPARISON__LHS, Types._Comparison, 0);
		public static final ExecutorProperty _Comparison__Operation = new EcoreExecutorProperty(MymetamodelPackage.Literals.COMPARISON__OPERATION, Types._Comparison, 1);
		public static final ExecutorProperty _Comparison__Rhs = new EcoreExecutorProperty(MymetamodelPackage.Literals.COMPARISON__RHS, Types._Comparison, 2);
		public static final ExecutorProperty _Comparison__constraintBlock = new EcoreExecutorProperty(MymetamodelPackage.Literals.COMPARISON__CONSTRAINT_BLOCK, Types._Comparison, 3);

		public static final ExecutorProperty _ConstraintBlock__Ordered = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__ORDERED, Types._ConstraintBlock, 0);
		public static final ExecutorProperty _ConstraintBlock__circuit = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__CIRCUIT, Types._ConstraintBlock, 1);
		public static final ExecutorProperty _ConstraintBlock__comparisons = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__COMPARISONS, Types._ConstraintBlock, 2);
		public static final ExecutorProperty _ConstraintBlock__letBindings = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__LET_BINDINGS, Types._ConstraintBlock, 3);
		public static final ExecutorProperty _ConstraintBlock__muxExpressions = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__MUX_EXPRESSIONS, Types._ConstraintBlock, 4);
		public static final ExecutorProperty _ConstraintBlock__subCircuitCalls = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__SUB_CIRCUIT_CALLS, Types._ConstraintBlock, 5);
		public static final ExecutorProperty _ConstraintBlock__unsafeBlocks = new EcoreExecutorProperty(MymetamodelPackage.Literals.CONSTRAINT_BLOCK__UNSAFE_BLOCKS, Types._ConstraintBlock, 6);

		public static final ExecutorProperty _LetBinding__Name = new EcoreExecutorProperty(MymetamodelPackage.Literals.LET_BINDING__NAME, Types._LetBinding, 0);
		public static final ExecutorProperty _LetBinding__Value = new EcoreExecutorProperty(MymetamodelPackage.Literals.LET_BINDING__VALUE, Types._LetBinding, 1);
		public static final ExecutorProperty _LetBinding__constraintBlock = new EcoreExecutorProperty(MymetamodelPackage.Literals.LET_BINDING__CONSTRAINT_BLOCK, Types._LetBinding, 2);

		public static final ExecutorProperty _MuxExpression__Condition = new EcoreExecutorProperty(MymetamodelPackage.Literals.MUX_EXPRESSION__CONDITION, Types._MuxExpression, 0);
		public static final ExecutorProperty _MuxExpression__FalseBranch = new EcoreExecutorProperty(MymetamodelPackage.Literals.MUX_EXPRESSION__FALSE_BRANCH, Types._MuxExpression, 1);
		public static final ExecutorProperty _MuxExpression__TrueBranch = new EcoreExecutorProperty(MymetamodelPackage.Literals.MUX_EXPRESSION__TRUE_BRANCH, Types._MuxExpression, 2);
		public static final ExecutorProperty _MuxExpression__constraintBlock = new EcoreExecutorProperty(MymetamodelPackage.Literals.MUX_EXPRESSION__CONSTRAINT_BLOCK, Types._MuxExpression, 3);

		public static final ExecutorProperty _Signal__ArraySize = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__ARRAY_SIZE, Types._Signal, 0);
		public static final ExecutorProperty _Signal__BitWidth = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__BIT_WIDTH, Types._Signal, 1);
		public static final ExecutorProperty _Signal__Direction = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__DIRECTION, Types._Signal, 2);
		public static final ExecutorProperty _Signal__ElementType = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__ELEMENT_TYPE, Types._Signal, 3);
		public static final ExecutorProperty _Signal__Name = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__NAME, Types._Signal, 4);
		public static final ExecutorProperty _Signal__Type = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__TYPE, Types._Signal, 5);
		public static final ExecutorProperty _Signal__Visibility = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__VISIBILITY, Types._Signal, 6);
		public static final ExecutorProperty _Signal__circuit = new EcoreExecutorProperty(MymetamodelPackage.Literals.SIGNAL__CIRCUIT, Types._Signal, 7);

		public static final ExecutorProperty _SubCircuit__Circuit__subCircuits = new ExecutorPropertyWithImplementation("Circuit", Types._SubCircuit, 0, new EcoreLibraryOppositeProperty(MymetamodelPackage.Literals.CIRCUIT__SUB_CIRCUITS));

		public static final ExecutorProperty _SubCircuitCall__TargetName = new EcoreExecutorProperty(MymetamodelPackage.Literals.SUB_CIRCUIT_CALL__TARGET_NAME, Types._SubCircuitCall, 0);
		public static final ExecutorProperty _SubCircuitCall__constraintBlock = new EcoreExecutorProperty(MymetamodelPackage.Literals.SUB_CIRCUIT_CALL__CONSTRAINT_BLOCK, Types._SubCircuitCall, 1);

		public static final ExecutorProperty _UnsafeBlock__Reason = new EcoreExecutorProperty(MymetamodelPackage.Literals.UNSAFE_BLOCK__REASON, Types._UnsafeBlock, 0);
		public static final ExecutorProperty _UnsafeBlock__constraintBlock = new EcoreExecutorProperty(MymetamodelPackage.Literals.UNSAFE_BLOCK__CONSTRAINT_BLOCK, Types._UnsafeBlock, 1);
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Annotation =
			{
				Fragments._Annotation__OclAny /* 0 */,
				Fragments._Annotation__OclElement /* 1 */,
				Fragments._Annotation__Annotation /* 2 */
			};
		private static final int /*@NonNull*/ [] __Annotation = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Circuit =
			{
				Fragments._Circuit__OclAny /* 0 */,
				Fragments._Circuit__OclElement /* 1 */,
				Fragments._Circuit__Circuit /* 2 */
			};
		private static final int /*@NonNull*/ [] __Circuit = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Comparison =
			{
				Fragments._Comparison__OclAny /* 0 */,
				Fragments._Comparison__OclElement /* 1 */,
				Fragments._Comparison__Comparison /* 2 */
			};
		private static final int /*@NonNull*/ [] __Comparison = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ConstraintBlock =
			{
				Fragments._ConstraintBlock__OclAny /* 0 */,
				Fragments._ConstraintBlock__OclElement /* 1 */,
				Fragments._ConstraintBlock__ConstraintBlock /* 2 */
			};
		private static final int /*@NonNull*/ [] __ConstraintBlock = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _EComparisonOperation =
			{
				Fragments._EComparisonOperation__OclAny /* 0 */,
				Fragments._EComparisonOperation__OclElement /* 1 */,
				Fragments._EComparisonOperation__OclType /* 2 */,
				Fragments._EComparisonOperation__OclEnumeration /* 3 */,
				Fragments._EComparisonOperation__EComparisonOperation /* 4 */
			};
		private static final int /*@NonNull*/ [] __EComparisonOperation = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ECurve =
			{
				Fragments._ECurve__OclAny /* 0 */,
				Fragments._ECurve__OclElement /* 1 */,
				Fragments._ECurve__OclType /* 2 */,
				Fragments._ECurve__OclEnumeration /* 3 */,
				Fragments._ECurve__ECurve /* 4 */
			};
		private static final int /*@NonNull*/ [] __ECurve = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _EDirection =
			{
				Fragments._EDirection__OclAny /* 0 */,
				Fragments._EDirection__OclElement /* 1 */,
				Fragments._EDirection__OclType /* 2 */,
				Fragments._EDirection__OclEnumeration /* 3 */,
				Fragments._EDirection__EDirection /* 4 */
			};
		private static final int /*@NonNull*/ [] __EDirection = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _EHashFunction =
			{
				Fragments._EHashFunction__OclAny /* 0 */,
				Fragments._EHashFunction__OclElement /* 1 */,
				Fragments._EHashFunction__OclType /* 2 */,
				Fragments._EHashFunction__OclEnumeration /* 3 */,
				Fragments._EHashFunction__EHashFunction /* 4 */
			};
		private static final int /*@NonNull*/ [] __EHashFunction = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _ESignalType =
			{
				Fragments._ESignalType__OclAny /* 0 */,
				Fragments._ESignalType__OclElement /* 1 */,
				Fragments._ESignalType__OclType /* 2 */,
				Fragments._ESignalType__OclEnumeration /* 3 */,
				Fragments._ESignalType__ESignalType /* 4 */
			};
		private static final int /*@NonNull*/ [] __ESignalType = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _EVisibility =
			{
				Fragments._EVisibility__OclAny /* 0 */,
				Fragments._EVisibility__OclElement /* 1 */,
				Fragments._EVisibility__OclType /* 2 */,
				Fragments._EVisibility__OclEnumeration /* 3 */,
				Fragments._EVisibility__EVisibility /* 4 */
			};
		private static final int /*@NonNull*/ [] __EVisibility = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _LetBinding =
			{
				Fragments._LetBinding__OclAny /* 0 */,
				Fragments._LetBinding__OclElement /* 1 */,
				Fragments._LetBinding__LetBinding /* 2 */
			};
		private static final int /*@NonNull*/ [] __LetBinding = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _MuxExpression =
			{
				Fragments._MuxExpression__OclAny /* 0 */,
				Fragments._MuxExpression__OclElement /* 1 */,
				Fragments._MuxExpression__MuxExpression /* 2 */
			};
		private static final int /*@NonNull*/ [] __MuxExpression = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Signal =
			{
				Fragments._Signal__OclAny /* 0 */,
				Fragments._Signal__OclElement /* 1 */,
				Fragments._Signal__Signal /* 2 */
			};
		private static final int /*@NonNull*/ [] __Signal = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SubCircuit =
			{
				Fragments._SubCircuit__OclAny /* 0 */,
				Fragments._SubCircuit__OclElement /* 1 */,
				Fragments._SubCircuit__Circuit /* 2 */,
				Fragments._SubCircuit__SubCircuit /* 3 */
			};
		private static final int /*@NonNull*/ [] __SubCircuit = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _SubCircuitCall =
			{
				Fragments._SubCircuitCall__OclAny /* 0 */,
				Fragments._SubCircuitCall__OclElement /* 1 */,
				Fragments._SubCircuitCall__SubCircuitCall /* 2 */
			};
		private static final int /*@NonNull*/ [] __SubCircuitCall = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _UnsafeBlock =
			{
				Fragments._UnsafeBlock__OclAny /* 0 */,
				Fragments._UnsafeBlock__OclElement /* 1 */,
				Fragments._UnsafeBlock__UnsafeBlock /* 2 */
			};
		private static final int /*@NonNull*/ [] __UnsafeBlock = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Annotation.initFragments(_Annotation, __Annotation);
			Types._Circuit.initFragments(_Circuit, __Circuit);
			Types._Comparison.initFragments(_Comparison, __Comparison);
			Types._ConstraintBlock.initFragments(_ConstraintBlock, __ConstraintBlock);
			Types._EComparisonOperation.initFragments(_EComparisonOperation, __EComparisonOperation);
			Types._ECurve.initFragments(_ECurve, __ECurve);
			Types._EDirection.initFragments(_EDirection, __EDirection);
			Types._EHashFunction.initFragments(_EHashFunction, __EHashFunction);
			Types._ESignalType.initFragments(_ESignalType, __ESignalType);
			Types._EVisibility.initFragments(_EVisibility, __EVisibility);
			Types._LetBinding.initFragments(_LetBinding, __LetBinding);
			Types._MuxExpression.initFragments(_MuxExpression, __MuxExpression);
			Types._Signal.initFragments(_Signal, __Signal);
			Types._SubCircuit.initFragments(_SubCircuit, __SubCircuit);
			Types._SubCircuitCall.initFragments(_SubCircuitCall, __SubCircuitCall);
			Types._UnsafeBlock.initFragments(_UnsafeBlock, __UnsafeBlock);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Annotation__Annotation = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Annotation__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Annotation__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Circuit__Circuit = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Circuit__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Circuit__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Comparison__Comparison = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Comparison__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Comparison__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ConstraintBlock__ConstraintBlock = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ConstraintBlock__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ConstraintBlock__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _EComparisonOperation__EComparisonOperation = {};
		private static final ExecutorOperation /*@NonNull*/ [] _EComparisonOperation__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EComparisonOperation__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EComparisonOperation__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EComparisonOperation__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ECurve__ECurve = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ECurve__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ECurve__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ECurve__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ECurve__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _EDirection__EDirection = {};
		private static final ExecutorOperation /*@NonNull*/ [] _EDirection__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EDirection__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EDirection__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EDirection__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _EHashFunction__EHashFunction = {};
		private static final ExecutorOperation /*@NonNull*/ [] _EHashFunction__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EHashFunction__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EHashFunction__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EHashFunction__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _ESignalType__ESignalType = {};
		private static final ExecutorOperation /*@NonNull*/ [] _ESignalType__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ESignalType__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ESignalType__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _ESignalType__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _EVisibility__EVisibility = {};
		private static final ExecutorOperation /*@NonNull*/ [] _EVisibility__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EVisibility__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EVisibility__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _EVisibility__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _LetBinding__LetBinding = {};
		private static final ExecutorOperation /*@NonNull*/ [] _LetBinding__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _LetBinding__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _MuxExpression__MuxExpression = {};
		private static final ExecutorOperation /*@NonNull*/ [] _MuxExpression__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _MuxExpression__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Signal__Signal = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Signal__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Signal__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuit__SubCircuit = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuit__Circuit = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuit__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuit__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuitCall__SubCircuitCall = {};
		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuitCall__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _SubCircuitCall__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _UnsafeBlock__UnsafeBlock = {};
		private static final ExecutorOperation /*@NonNull*/ [] _UnsafeBlock__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _UnsafeBlock__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances() */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Annotation__Annotation.initOperations(_Annotation__Annotation);
			Fragments._Annotation__OclAny.initOperations(_Annotation__OclAny);
			Fragments._Annotation__OclElement.initOperations(_Annotation__OclElement);

			Fragments._Circuit__Circuit.initOperations(_Circuit__Circuit);
			Fragments._Circuit__OclAny.initOperations(_Circuit__OclAny);
			Fragments._Circuit__OclElement.initOperations(_Circuit__OclElement);

			Fragments._Comparison__Comparison.initOperations(_Comparison__Comparison);
			Fragments._Comparison__OclAny.initOperations(_Comparison__OclAny);
			Fragments._Comparison__OclElement.initOperations(_Comparison__OclElement);

			Fragments._ConstraintBlock__ConstraintBlock.initOperations(_ConstraintBlock__ConstraintBlock);
			Fragments._ConstraintBlock__OclAny.initOperations(_ConstraintBlock__OclAny);
			Fragments._ConstraintBlock__OclElement.initOperations(_ConstraintBlock__OclElement);

			Fragments._EComparisonOperation__EComparisonOperation.initOperations(_EComparisonOperation__EComparisonOperation);
			Fragments._EComparisonOperation__OclAny.initOperations(_EComparisonOperation__OclAny);
			Fragments._EComparisonOperation__OclElement.initOperations(_EComparisonOperation__OclElement);
			Fragments._EComparisonOperation__OclEnumeration.initOperations(_EComparisonOperation__OclEnumeration);
			Fragments._EComparisonOperation__OclType.initOperations(_EComparisonOperation__OclType);

			Fragments._ECurve__ECurve.initOperations(_ECurve__ECurve);
			Fragments._ECurve__OclAny.initOperations(_ECurve__OclAny);
			Fragments._ECurve__OclElement.initOperations(_ECurve__OclElement);
			Fragments._ECurve__OclEnumeration.initOperations(_ECurve__OclEnumeration);
			Fragments._ECurve__OclType.initOperations(_ECurve__OclType);

			Fragments._EDirection__EDirection.initOperations(_EDirection__EDirection);
			Fragments._EDirection__OclAny.initOperations(_EDirection__OclAny);
			Fragments._EDirection__OclElement.initOperations(_EDirection__OclElement);
			Fragments._EDirection__OclEnumeration.initOperations(_EDirection__OclEnumeration);
			Fragments._EDirection__OclType.initOperations(_EDirection__OclType);

			Fragments._EHashFunction__EHashFunction.initOperations(_EHashFunction__EHashFunction);
			Fragments._EHashFunction__OclAny.initOperations(_EHashFunction__OclAny);
			Fragments._EHashFunction__OclElement.initOperations(_EHashFunction__OclElement);
			Fragments._EHashFunction__OclEnumeration.initOperations(_EHashFunction__OclEnumeration);
			Fragments._EHashFunction__OclType.initOperations(_EHashFunction__OclType);

			Fragments._ESignalType__ESignalType.initOperations(_ESignalType__ESignalType);
			Fragments._ESignalType__OclAny.initOperations(_ESignalType__OclAny);
			Fragments._ESignalType__OclElement.initOperations(_ESignalType__OclElement);
			Fragments._ESignalType__OclEnumeration.initOperations(_ESignalType__OclEnumeration);
			Fragments._ESignalType__OclType.initOperations(_ESignalType__OclType);

			Fragments._EVisibility__EVisibility.initOperations(_EVisibility__EVisibility);
			Fragments._EVisibility__OclAny.initOperations(_EVisibility__OclAny);
			Fragments._EVisibility__OclElement.initOperations(_EVisibility__OclElement);
			Fragments._EVisibility__OclEnumeration.initOperations(_EVisibility__OclEnumeration);
			Fragments._EVisibility__OclType.initOperations(_EVisibility__OclType);

			Fragments._LetBinding__LetBinding.initOperations(_LetBinding__LetBinding);
			Fragments._LetBinding__OclAny.initOperations(_LetBinding__OclAny);
			Fragments._LetBinding__OclElement.initOperations(_LetBinding__OclElement);

			Fragments._MuxExpression__MuxExpression.initOperations(_MuxExpression__MuxExpression);
			Fragments._MuxExpression__OclAny.initOperations(_MuxExpression__OclAny);
			Fragments._MuxExpression__OclElement.initOperations(_MuxExpression__OclElement);

			Fragments._Signal__OclAny.initOperations(_Signal__OclAny);
			Fragments._Signal__OclElement.initOperations(_Signal__OclElement);
			Fragments._Signal__Signal.initOperations(_Signal__Signal);

			Fragments._SubCircuit__Circuit.initOperations(_SubCircuit__Circuit);
			Fragments._SubCircuit__OclAny.initOperations(_SubCircuit__OclAny);
			Fragments._SubCircuit__OclElement.initOperations(_SubCircuit__OclElement);
			Fragments._SubCircuit__SubCircuit.initOperations(_SubCircuit__SubCircuit);

			Fragments._SubCircuitCall__OclAny.initOperations(_SubCircuitCall__OclAny);
			Fragments._SubCircuitCall__OclElement.initOperations(_SubCircuitCall__OclElement);
			Fragments._SubCircuitCall__SubCircuitCall.initOperations(_SubCircuitCall__SubCircuitCall);

			Fragments._UnsafeBlock__OclAny.initOperations(_UnsafeBlock__OclAny);
			Fragments._UnsafeBlock__OclElement.initOperations(_UnsafeBlock__OclElement);
			Fragments._UnsafeBlock__UnsafeBlock.initOperations(_UnsafeBlock__UnsafeBlock);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Annotation = {
			MymetamodelTables.Properties._Annotation__Curve,
			MymetamodelTables.Properties._Annotation__HashFunction,
			MymetamodelTables.Properties._Annotation__circuit,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Circuit = {
			MymetamodelTables.Properties._Circuit__Name,
			MymetamodelTables.Properties._Circuit__annotations,
			MymetamodelTables.Properties._Circuit__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			MymetamodelTables.Properties._Circuit__signals,
			MymetamodelTables.Properties._Circuit__subCircuits
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Comparison = {
			MymetamodelTables.Properties._Comparison__Lhs,
			MymetamodelTables.Properties._Comparison__Operation,
			MymetamodelTables.Properties._Comparison__Rhs,
			MymetamodelTables.Properties._Comparison__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ConstraintBlock = {
			MymetamodelTables.Properties._ConstraintBlock__Ordered,
			MymetamodelTables.Properties._ConstraintBlock__circuit,
			MymetamodelTables.Properties._ConstraintBlock__comparisons,
			MymetamodelTables.Properties._ConstraintBlock__letBindings,
			MymetamodelTables.Properties._ConstraintBlock__muxExpressions,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			MymetamodelTables.Properties._ConstraintBlock__subCircuitCalls,
			MymetamodelTables.Properties._ConstraintBlock__unsafeBlocks
		};

		private static final ExecutorProperty /*@NonNull*/ [] _EComparisonOperation = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ECurve = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _EDirection = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _EHashFunction = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _ESignalType = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _EVisibility = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _LetBinding = {
			MymetamodelTables.Properties._LetBinding__Name,
			MymetamodelTables.Properties._LetBinding__Value,
			MymetamodelTables.Properties._LetBinding__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _MuxExpression = {
			MymetamodelTables.Properties._MuxExpression__Condition,
			MymetamodelTables.Properties._MuxExpression__FalseBranch,
			MymetamodelTables.Properties._MuxExpression__TrueBranch,
			MymetamodelTables.Properties._MuxExpression__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Signal = {
			MymetamodelTables.Properties._Signal__ArraySize,
			MymetamodelTables.Properties._Signal__BitWidth,
			MymetamodelTables.Properties._Signal__Direction,
			MymetamodelTables.Properties._Signal__ElementType,
			MymetamodelTables.Properties._Signal__Name,
			MymetamodelTables.Properties._Signal__Type,
			MymetamodelTables.Properties._Signal__Visibility,
			MymetamodelTables.Properties._Signal__circuit,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SubCircuit = {
			MymetamodelTables.Properties._Circuit__Name,
			MymetamodelTables.Properties._Circuit__annotations,
			MymetamodelTables.Properties._Circuit__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			MymetamodelTables.Properties._Circuit__signals,
			MymetamodelTables.Properties._Circuit__subCircuits
		};

		private static final ExecutorProperty /*@NonNull*/ [] _SubCircuitCall = {
			MymetamodelTables.Properties._SubCircuitCall__TargetName,
			MymetamodelTables.Properties._SubCircuitCall__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _UnsafeBlock = {
			MymetamodelTables.Properties._UnsafeBlock__Reason,
			MymetamodelTables.Properties._UnsafeBlock__constraintBlock,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Annotation__Annotation.initProperties(_Annotation);
			Fragments._Circuit__Circuit.initProperties(_Circuit);
			Fragments._Comparison__Comparison.initProperties(_Comparison);
			Fragments._ConstraintBlock__ConstraintBlock.initProperties(_ConstraintBlock);
			Fragments._EComparisonOperation__EComparisonOperation.initProperties(_EComparisonOperation);
			Fragments._ECurve__ECurve.initProperties(_ECurve);
			Fragments._EDirection__EDirection.initProperties(_EDirection);
			Fragments._EHashFunction__EHashFunction.initProperties(_EHashFunction);
			Fragments._ESignalType__ESignalType.initProperties(_ESignalType);
			Fragments._EVisibility__EVisibility.initProperties(_EVisibility);
			Fragments._LetBinding__LetBinding.initProperties(_LetBinding);
			Fragments._MuxExpression__MuxExpression.initProperties(_MuxExpression);
			Fragments._Signal__Signal.initProperties(_Signal);
			Fragments._SubCircuit__SubCircuit.initProperties(_SubCircuit);
			Fragments._SubCircuitCall__SubCircuitCall.initProperties(_SubCircuitCall);
			Fragments._UnsafeBlock__UnsafeBlock.initProperties(_UnsafeBlock);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _EComparisonOperation__eq = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECOMPARISON_OPERATION.getEEnumLiteral("eq"), Types._EComparisonOperation, 0);
		public static final EcoreExecutorEnumerationLiteral _EComparisonOperation__gt = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECOMPARISON_OPERATION.getEEnumLiteral("gt"), Types._EComparisonOperation, 1);
		public static final EcoreExecutorEnumerationLiteral _EComparisonOperation__gte = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECOMPARISON_OPERATION.getEEnumLiteral("gte"), Types._EComparisonOperation, 2);
		public static final EcoreExecutorEnumerationLiteral _EComparisonOperation__lt = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECOMPARISON_OPERATION.getEEnumLiteral("lt"), Types._EComparisonOperation, 3);
		public static final EcoreExecutorEnumerationLiteral _EComparisonOperation__lte = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECOMPARISON_OPERATION.getEEnumLiteral("lte"), Types._EComparisonOperation, 4);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _EComparisonOperation = {
			_EComparisonOperation__eq,
			_EComparisonOperation__gt,
			_EComparisonOperation__gte,
			_EComparisonOperation__lt,
			_EComparisonOperation__lte
		};

		public static final EcoreExecutorEnumerationLiteral _ECurve__bn128 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECURVE.getEEnumLiteral("bn128"), Types._ECurve, 0);
		public static final EcoreExecutorEnumerationLiteral _ECurve__bls12_381 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ECURVE.getEEnumLiteral("bls12_381"), Types._ECurve, 1);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _ECurve = {
			_ECurve__bn128,
			_ECurve__bls12_381
		};

		public static final EcoreExecutorEnumerationLiteral _EDirection__Input = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EDIRECTION.getEEnumLiteral("Input"), Types._EDirection, 0);
		public static final EcoreExecutorEnumerationLiteral _EDirection__Output = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EDIRECTION.getEEnumLiteral("Output"), Types._EDirection, 1);
		public static final EcoreExecutorEnumerationLiteral _EDirection__Intermediate = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EDIRECTION.getEEnumLiteral("Intermediate"), Types._EDirection, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _EDirection = {
			_EDirection__Input,
			_EDirection__Output,
			_EDirection__Intermediate
		};

		public static final EcoreExecutorEnumerationLiteral _EHashFunction__Poseidon = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EHASH_FUNCTION.getEEnumLiteral("Poseidon"), Types._EHashFunction, 0);
		public static final EcoreExecutorEnumerationLiteral _EHashFunction__MiMC = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EHASH_FUNCTION.getEEnumLiteral("MiMC"), Types._EHashFunction, 1);
		public static final EcoreExecutorEnumerationLiteral _EHashFunction__SHA256 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EHASH_FUNCTION.getEEnumLiteral("SHA256"), Types._EHashFunction, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _EHashFunction = {
			_EHashFunction__Poseidon,
			_EHashFunction__MiMC,
			_EHashFunction__SHA256
		};

		public static final EcoreExecutorEnumerationLiteral _ESignalType__u8 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("u8"), Types._ESignalType, 0);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__u16 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("u16"), Types._ESignalType, 1);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__u32 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("u32"), Types._ESignalType, 2);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__u64 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("u64"), Types._ESignalType, 3);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__u128 = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("u128"), Types._ESignalType, 4);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__Boolean = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("Boolean"), Types._ESignalType, 5);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__Field = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("Field"), Types._ESignalType, 6);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__Bits = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("Bits"), Types._ESignalType, 7);
		public static final EcoreExecutorEnumerationLiteral _ESignalType__Array = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.ESIGNAL_TYPE.getEEnumLiteral("Array"), Types._ESignalType, 8);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _ESignalType = {
			_ESignalType__u8,
			_ESignalType__u16,
			_ESignalType__u32,
			_ESignalType__u64,
			_ESignalType__u128,
			_ESignalType__Boolean,
			_ESignalType__Field,
			_ESignalType__Bits,
			_ESignalType__Array
		};

		public static final EcoreExecutorEnumerationLiteral _EVisibility__Private = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EVISIBILITY.getEEnumLiteral("Private"), Types._EVisibility, 0);
		public static final EcoreExecutorEnumerationLiteral _EVisibility__Public = new EcoreExecutorEnumerationLiteral(MymetamodelPackage.Literals.EVISIBILITY.getEEnumLiteral("Public"), Types._EVisibility, 1);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _EVisibility = {
			_EVisibility__Private,
			_EVisibility__Public
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._EComparisonOperation.initLiterals(_EComparisonOperation);
			Types._ECurve.initLiterals(_ECurve);
			Types._EDirection.initLiterals(_EDirection);
			Types._EHashFunction.initLiterals(_EHashFunction);
			Types._ESignalType.initLiterals(_ESignalType);
			Types._EVisibility.initLiterals(_EVisibility);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of MymetamodelTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new MymetamodelTables();
	}

	private MymetamodelTables() {
		super(MymetamodelPackage.eNS_URI);
	}

	/*
	 * The EClasses whose instances should be cached to support allInstances().
	 */
	private static final EClass allInstancesEClasses /*@NonNull*/ [] = {
		MymetamodelPackage.Literals.CIRCUIT,
		MymetamodelPackage.Literals.SUB_CIRCUIT
	};

	@Override
	public EClass /*@NonNull*/ [] basicGetAllInstancesClasses() {
		return allInstancesEClasses;
	}
}
