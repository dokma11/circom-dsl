package org.xtext.example.mydsl.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import org.xtext.example.mydsl.services.MyDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalMyDslParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'Annotation'", "'{'", "'Curve'", "'HashFunction'", "'}'", "'bn128'", "'bls12_381'", "'Poseidon'", "'MiMC'", "'SHA256'"
    };
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int RULE_INT=5;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__20=20;

    // delegates
    // delegators


        public InternalMyDslParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalMyDslParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalMyDslParser.tokenNames; }
    public String getGrammarFileName() { return "InternalMyDsl.g"; }



     	private MyDslGrammarAccess grammarAccess;

        public InternalMyDslParser(TokenStream input, MyDslGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "Annotation";
       	}

       	@Override
       	protected MyDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleAnnotation"
    // InternalMyDsl.g:65:1: entryRuleAnnotation returns [EObject current=null] : iv_ruleAnnotation= ruleAnnotation EOF ;
    public final EObject entryRuleAnnotation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleAnnotation = null;


        try {
            // InternalMyDsl.g:65:51: (iv_ruleAnnotation= ruleAnnotation EOF )
            // InternalMyDsl.g:66:2: iv_ruleAnnotation= ruleAnnotation EOF
            {
             newCompositeNode(grammarAccess.getAnnotationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleAnnotation=ruleAnnotation();

            state._fsp--;

             current =iv_ruleAnnotation; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleAnnotation"


    // $ANTLR start "ruleAnnotation"
    // InternalMyDsl.g:72:1: ruleAnnotation returns [EObject current=null] : ( () otherlv_1= 'Annotation' otherlv_2= '{' (otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) ) )? (otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) ) )? otherlv_7= '}' ) ;
    public final EObject ruleAnnotation() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Enumerator lv_Curve_4_0 = null;

        Enumerator lv_HashFunction_6_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:78:2: ( ( () otherlv_1= 'Annotation' otherlv_2= '{' (otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) ) )? (otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) ) )? otherlv_7= '}' ) )
            // InternalMyDsl.g:79:2: ( () otherlv_1= 'Annotation' otherlv_2= '{' (otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) ) )? (otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) ) )? otherlv_7= '}' )
            {
            // InternalMyDsl.g:79:2: ( () otherlv_1= 'Annotation' otherlv_2= '{' (otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) ) )? (otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) ) )? otherlv_7= '}' )
            // InternalMyDsl.g:80:3: () otherlv_1= 'Annotation' otherlv_2= '{' (otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) ) )? (otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) ) )? otherlv_7= '}'
            {
            // InternalMyDsl.g:80:3: ()
            // InternalMyDsl.g:81:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getAnnotationAccess().getAnnotationAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_1, grammarAccess.getAnnotationAccess().getAnnotationKeyword_1());
            		
            otherlv_2=(Token)match(input,12,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getAnnotationAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalMyDsl.g:95:3: (otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) ) )?
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==13) ) {
                alt1=1;
            }
            switch (alt1) {
                case 1 :
                    // InternalMyDsl.g:96:4: otherlv_3= 'Curve' ( (lv_Curve_4_0= ruleECurve ) )
                    {
                    otherlv_3=(Token)match(input,13,FOLLOW_5); 

                    				newLeafNode(otherlv_3, grammarAccess.getAnnotationAccess().getCurveKeyword_3_0());
                    			
                    // InternalMyDsl.g:100:4: ( (lv_Curve_4_0= ruleECurve ) )
                    // InternalMyDsl.g:101:5: (lv_Curve_4_0= ruleECurve )
                    {
                    // InternalMyDsl.g:101:5: (lv_Curve_4_0= ruleECurve )
                    // InternalMyDsl.g:102:6: lv_Curve_4_0= ruleECurve
                    {

                    						newCompositeNode(grammarAccess.getAnnotationAccess().getCurveECurveEnumRuleCall_3_1_0());
                    					
                    pushFollow(FOLLOW_6);
                    lv_Curve_4_0=ruleECurve();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getAnnotationRule());
                    						}
                    						set(
                    							current,
                    							"Curve",
                    							lv_Curve_4_0,
                    							"org.xtext.example.mydsl.MyDsl.ECurve");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            // InternalMyDsl.g:120:3: (otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) ) )?
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==14) ) {
                alt2=1;
            }
            switch (alt2) {
                case 1 :
                    // InternalMyDsl.g:121:4: otherlv_5= 'HashFunction' ( (lv_HashFunction_6_0= ruleEHashFunction ) )
                    {
                    otherlv_5=(Token)match(input,14,FOLLOW_7); 

                    				newLeafNode(otherlv_5, grammarAccess.getAnnotationAccess().getHashFunctionKeyword_4_0());
                    			
                    // InternalMyDsl.g:125:4: ( (lv_HashFunction_6_0= ruleEHashFunction ) )
                    // InternalMyDsl.g:126:5: (lv_HashFunction_6_0= ruleEHashFunction )
                    {
                    // InternalMyDsl.g:126:5: (lv_HashFunction_6_0= ruleEHashFunction )
                    // InternalMyDsl.g:127:6: lv_HashFunction_6_0= ruleEHashFunction
                    {

                    						newCompositeNode(grammarAccess.getAnnotationAccess().getHashFunctionEHashFunctionEnumRuleCall_4_1_0());
                    					
                    pushFollow(FOLLOW_8);
                    lv_HashFunction_6_0=ruleEHashFunction();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getAnnotationRule());
                    						}
                    						set(
                    							current,
                    							"HashFunction",
                    							lv_HashFunction_6_0,
                    							"org.xtext.example.mydsl.MyDsl.EHashFunction");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;

            }

            otherlv_7=(Token)match(input,15,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getAnnotationAccess().getRightCurlyBracketKeyword_5());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleAnnotation"


    // $ANTLR start "ruleECurve"
    // InternalMyDsl.g:153:1: ruleECurve returns [Enumerator current=null] : ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) ) ;
    public final Enumerator ruleECurve() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMyDsl.g:159:2: ( ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) ) )
            // InternalMyDsl.g:160:2: ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) )
            {
            // InternalMyDsl.g:160:2: ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==16) ) {
                alt3=1;
            }
            else if ( (LA3_0==17) ) {
                alt3=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalMyDsl.g:161:3: (enumLiteral_0= 'bn128' )
                    {
                    // InternalMyDsl.g:161:3: (enumLiteral_0= 'bn128' )
                    // InternalMyDsl.g:162:4: enumLiteral_0= 'bn128'
                    {
                    enumLiteral_0=(Token)match(input,16,FOLLOW_2); 

                    				current = grammarAccess.getECurveAccess().getBn128EnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getECurveAccess().getBn128EnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:169:3: (enumLiteral_1= 'bls12_381' )
                    {
                    // InternalMyDsl.g:169:3: (enumLiteral_1= 'bls12_381' )
                    // InternalMyDsl.g:170:4: enumLiteral_1= 'bls12_381'
                    {
                    enumLiteral_1=(Token)match(input,17,FOLLOW_2); 

                    				current = grammarAccess.getECurveAccess().getBls12_381EnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getECurveAccess().getBls12_381EnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleECurve"


    // $ANTLR start "ruleEHashFunction"
    // InternalMyDsl.g:180:1: ruleEHashFunction returns [Enumerator current=null] : ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) ) ;
    public final Enumerator ruleEHashFunction() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalMyDsl.g:186:2: ( ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) ) )
            // InternalMyDsl.g:187:2: ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) )
            {
            // InternalMyDsl.g:187:2: ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) )
            int alt4=3;
            switch ( input.LA(1) ) {
            case 18:
                {
                alt4=1;
                }
                break;
            case 19:
                {
                alt4=2;
                }
                break;
            case 20:
                {
                alt4=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalMyDsl.g:188:3: (enumLiteral_0= 'Poseidon' )
                    {
                    // InternalMyDsl.g:188:3: (enumLiteral_0= 'Poseidon' )
                    // InternalMyDsl.g:189:4: enumLiteral_0= 'Poseidon'
                    {
                    enumLiteral_0=(Token)match(input,18,FOLLOW_2); 

                    				current = grammarAccess.getEHashFunctionAccess().getPoseidonEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEHashFunctionAccess().getPoseidonEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:196:3: (enumLiteral_1= 'MiMC' )
                    {
                    // InternalMyDsl.g:196:3: (enumLiteral_1= 'MiMC' )
                    // InternalMyDsl.g:197:4: enumLiteral_1= 'MiMC'
                    {
                    enumLiteral_1=(Token)match(input,19,FOLLOW_2); 

                    				current = grammarAccess.getEHashFunctionAccess().getMiMCEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEHashFunctionAccess().getMiMCEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:204:3: (enumLiteral_2= 'SHA256' )
                    {
                    // InternalMyDsl.g:204:3: (enumLiteral_2= 'SHA256' )
                    // InternalMyDsl.g:205:4: enumLiteral_2= 'SHA256'
                    {
                    enumLiteral_2=(Token)match(input,20,FOLLOW_2); 

                    				current = grammarAccess.getEHashFunctionAccess().getSHA256EnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getEHashFunctionAccess().getSHA256EnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleEHashFunction"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x000000000000E000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000030000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x00000000001C0000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});

}