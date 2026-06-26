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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'circuit'", "'{'", "'}'", "'subcircuit'", "':'", "'bitWidth'", "'size'", "','", "'elementType'", "';'", "'constrain'", "'let'", "'='", "'mux'", "'('", "')'", "'unsafe'", "'@reason'", "'@curve'", "'@hash'", "'private'", "'public'", "'input'", "'output'", "'inter'", "'u8'", "'u16'", "'u32'", "'u64'", "'u128'", "'bool'", "'Field'", "'Bits'", "'Array'", "'=='", "'>'", "'>='", "'<'", "'<='", "'bn128'", "'bls12_381'", "'Poseidon'", "'MiMC'", "'SHA256'"
    };
    public static final int T__50=50;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int RULE_ID=4;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int RULE_INT=5;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int EOF=-1;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;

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
        	return "Circuit";
       	}

       	@Override
       	protected MyDslGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleCircuit"
    // InternalMyDsl.g:65:1: entryRuleCircuit returns [EObject current=null] : iv_ruleCircuit= ruleCircuit EOF ;
    public final EObject entryRuleCircuit() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCircuit = null;


        try {
            // InternalMyDsl.g:65:48: (iv_ruleCircuit= ruleCircuit EOF )
            // InternalMyDsl.g:66:2: iv_ruleCircuit= ruleCircuit EOF
            {
             newCompositeNode(grammarAccess.getCircuitRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCircuit=ruleCircuit();

            state._fsp--;

             current =iv_ruleCircuit; 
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
    // $ANTLR end "entryRuleCircuit"


    // $ANTLR start "ruleCircuit"
    // InternalMyDsl.g:72:1: ruleCircuit returns [EObject current=null] : ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'circuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) ( (lv_subCircuits_6_0= ruleSubCircuit ) )* otherlv_7= '}' ) ;
    public final EObject ruleCircuit() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token lv_Name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_7=null;
        EObject lv_annotations_0_0 = null;

        EObject lv_signals_4_0 = null;

        EObject lv_constraintBlock_5_0 = null;

        EObject lv_subCircuits_6_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:78:2: ( ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'circuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) ( (lv_subCircuits_6_0= ruleSubCircuit ) )* otherlv_7= '}' ) )
            // InternalMyDsl.g:79:2: ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'circuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) ( (lv_subCircuits_6_0= ruleSubCircuit ) )* otherlv_7= '}' )
            {
            // InternalMyDsl.g:79:2: ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'circuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) ( (lv_subCircuits_6_0= ruleSubCircuit ) )* otherlv_7= '}' )
            // InternalMyDsl.g:80:3: ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'circuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) ( (lv_subCircuits_6_0= ruleSubCircuit ) )* otherlv_7= '}'
            {
            // InternalMyDsl.g:80:3: ( (lv_annotations_0_0= ruleCircuitAnnotation ) )*
            loop1:
            do {
                int alt1=2;
                int LA1_0 = input.LA(1);

                if ( ((LA1_0>=29 && LA1_0<=30)) ) {
                    alt1=1;
                }


                switch (alt1) {
            	case 1 :
            	    // InternalMyDsl.g:81:4: (lv_annotations_0_0= ruleCircuitAnnotation )
            	    {
            	    // InternalMyDsl.g:81:4: (lv_annotations_0_0= ruleCircuitAnnotation )
            	    // InternalMyDsl.g:82:5: lv_annotations_0_0= ruleCircuitAnnotation
            	    {

            	    					newCompositeNode(grammarAccess.getCircuitAccess().getAnnotationsCircuitAnnotationParserRuleCall_0_0());
            	    				
            	    pushFollow(FOLLOW_3);
            	    lv_annotations_0_0=ruleCircuitAnnotation();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCircuitRule());
            	    					}
            	    					add(
            	    						current,
            	    						"annotations",
            	    						lv_annotations_0_0,
            	    						"org.xtext.example.mydsl.MyDsl.CircuitAnnotation");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop1;
                }
            } while (true);

            otherlv_1=(Token)match(input,11,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getCircuitAccess().getCircuitKeyword_1());
            		
            // InternalMyDsl.g:103:3: ( (lv_Name_2_0= RULE_ID ) )
            // InternalMyDsl.g:104:4: (lv_Name_2_0= RULE_ID )
            {
            // InternalMyDsl.g:104:4: (lv_Name_2_0= RULE_ID )
            // InternalMyDsl.g:105:5: lv_Name_2_0= RULE_ID
            {
            lv_Name_2_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_Name_2_0, grammarAccess.getCircuitAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getCircuitRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Name",
            						lv_Name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getCircuitAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalMyDsl.g:125:3: ( (lv_signals_4_0= ruleSignal ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0>=31 && LA2_0<=32)) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalMyDsl.g:126:4: (lv_signals_4_0= ruleSignal )
            	    {
            	    // InternalMyDsl.g:126:4: (lv_signals_4_0= ruleSignal )
            	    // InternalMyDsl.g:127:5: lv_signals_4_0= ruleSignal
            	    {

            	    					newCompositeNode(grammarAccess.getCircuitAccess().getSignalsSignalParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_signals_4_0=ruleSignal();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCircuitRule());
            	    					}
            	    					add(
            	    						current,
            	    						"signals",
            	    						lv_signals_4_0,
            	    						"org.xtext.example.mydsl.MyDsl.Signal");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            // InternalMyDsl.g:144:3: ( (lv_constraintBlock_5_0= ruleConstraintBlock ) )
            // InternalMyDsl.g:145:4: (lv_constraintBlock_5_0= ruleConstraintBlock )
            {
            // InternalMyDsl.g:145:4: (lv_constraintBlock_5_0= ruleConstraintBlock )
            // InternalMyDsl.g:146:5: lv_constraintBlock_5_0= ruleConstraintBlock
            {

            					newCompositeNode(grammarAccess.getCircuitAccess().getConstraintBlockConstraintBlockParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_7);
            lv_constraintBlock_5_0=ruleConstraintBlock();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCircuitRule());
            					}
            					set(
            						current,
            						"constraintBlock",
            						lv_constraintBlock_5_0,
            						"org.xtext.example.mydsl.MyDsl.ConstraintBlock");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:163:3: ( (lv_subCircuits_6_0= ruleSubCircuit ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==14||(LA3_0>=29 && LA3_0<=30)) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalMyDsl.g:164:4: (lv_subCircuits_6_0= ruleSubCircuit )
            	    {
            	    // InternalMyDsl.g:164:4: (lv_subCircuits_6_0= ruleSubCircuit )
            	    // InternalMyDsl.g:165:5: lv_subCircuits_6_0= ruleSubCircuit
            	    {

            	    					newCompositeNode(grammarAccess.getCircuitAccess().getSubCircuitsSubCircuitParserRuleCall_6_0());
            	    				
            	    pushFollow(FOLLOW_7);
            	    lv_subCircuits_6_0=ruleSubCircuit();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getCircuitRule());
            	    					}
            	    					add(
            	    						current,
            	    						"subCircuits",
            	    						lv_subCircuits_6_0,
            	    						"org.xtext.example.mydsl.MyDsl.SubCircuit");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            otherlv_7=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getCircuitAccess().getRightCurlyBracketKeyword_7());
            		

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
    // $ANTLR end "ruleCircuit"


    // $ANTLR start "entryRuleSubCircuit"
    // InternalMyDsl.g:190:1: entryRuleSubCircuit returns [EObject current=null] : iv_ruleSubCircuit= ruleSubCircuit EOF ;
    public final EObject entryRuleSubCircuit() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSubCircuit = null;


        try {
            // InternalMyDsl.g:190:51: (iv_ruleSubCircuit= ruleSubCircuit EOF )
            // InternalMyDsl.g:191:2: iv_ruleSubCircuit= ruleSubCircuit EOF
            {
             newCompositeNode(grammarAccess.getSubCircuitRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSubCircuit=ruleSubCircuit();

            state._fsp--;

             current =iv_ruleSubCircuit; 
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
    // $ANTLR end "entryRuleSubCircuit"


    // $ANTLR start "ruleSubCircuit"
    // InternalMyDsl.g:197:1: ruleSubCircuit returns [EObject current=null] : ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'subcircuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) otherlv_6= '}' ) ;
    public final EObject ruleSubCircuit() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token lv_Name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_6=null;
        EObject lv_annotations_0_0 = null;

        EObject lv_signals_4_0 = null;

        EObject lv_constraintBlock_5_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:203:2: ( ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'subcircuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) otherlv_6= '}' ) )
            // InternalMyDsl.g:204:2: ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'subcircuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) otherlv_6= '}' )
            {
            // InternalMyDsl.g:204:2: ( ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'subcircuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) otherlv_6= '}' )
            // InternalMyDsl.g:205:3: ( (lv_annotations_0_0= ruleCircuitAnnotation ) )* otherlv_1= 'subcircuit' ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= '{' ( (lv_signals_4_0= ruleSignal ) )* ( (lv_constraintBlock_5_0= ruleConstraintBlock ) ) otherlv_6= '}'
            {
            // InternalMyDsl.g:205:3: ( (lv_annotations_0_0= ruleCircuitAnnotation ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( ((LA4_0>=29 && LA4_0<=30)) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalMyDsl.g:206:4: (lv_annotations_0_0= ruleCircuitAnnotation )
            	    {
            	    // InternalMyDsl.g:206:4: (lv_annotations_0_0= ruleCircuitAnnotation )
            	    // InternalMyDsl.g:207:5: lv_annotations_0_0= ruleCircuitAnnotation
            	    {

            	    					newCompositeNode(grammarAccess.getSubCircuitAccess().getAnnotationsCircuitAnnotationParserRuleCall_0_0());
            	    				
            	    pushFollow(FOLLOW_8);
            	    lv_annotations_0_0=ruleCircuitAnnotation();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSubCircuitRule());
            	    					}
            	    					add(
            	    						current,
            	    						"annotations",
            	    						lv_annotations_0_0,
            	    						"org.xtext.example.mydsl.MyDsl.CircuitAnnotation");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            otherlv_1=(Token)match(input,14,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getSubCircuitAccess().getSubcircuitKeyword_1());
            		
            // InternalMyDsl.g:228:3: ( (lv_Name_2_0= RULE_ID ) )
            // InternalMyDsl.g:229:4: (lv_Name_2_0= RULE_ID )
            {
            // InternalMyDsl.g:229:4: (lv_Name_2_0= RULE_ID )
            // InternalMyDsl.g:230:5: lv_Name_2_0= RULE_ID
            {
            lv_Name_2_0=(Token)match(input,RULE_ID,FOLLOW_5); 

            					newLeafNode(lv_Name_2_0, grammarAccess.getSubCircuitAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSubCircuitRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Name",
            						lv_Name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,12,FOLLOW_6); 

            			newLeafNode(otherlv_3, grammarAccess.getSubCircuitAccess().getLeftCurlyBracketKeyword_3());
            		
            // InternalMyDsl.g:250:3: ( (lv_signals_4_0= ruleSignal ) )*
            loop5:
            do {
                int alt5=2;
                int LA5_0 = input.LA(1);

                if ( ((LA5_0>=31 && LA5_0<=32)) ) {
                    alt5=1;
                }


                switch (alt5) {
            	case 1 :
            	    // InternalMyDsl.g:251:4: (lv_signals_4_0= ruleSignal )
            	    {
            	    // InternalMyDsl.g:251:4: (lv_signals_4_0= ruleSignal )
            	    // InternalMyDsl.g:252:5: lv_signals_4_0= ruleSignal
            	    {

            	    					newCompositeNode(grammarAccess.getSubCircuitAccess().getSignalsSignalParserRuleCall_4_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_signals_4_0=ruleSignal();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSubCircuitRule());
            	    					}
            	    					add(
            	    						current,
            	    						"signals",
            	    						lv_signals_4_0,
            	    						"org.xtext.example.mydsl.MyDsl.Signal");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop5;
                }
            } while (true);

            // InternalMyDsl.g:269:3: ( (lv_constraintBlock_5_0= ruleConstraintBlock ) )
            // InternalMyDsl.g:270:4: (lv_constraintBlock_5_0= ruleConstraintBlock )
            {
            // InternalMyDsl.g:270:4: (lv_constraintBlock_5_0= ruleConstraintBlock )
            // InternalMyDsl.g:271:5: lv_constraintBlock_5_0= ruleConstraintBlock
            {

            					newCompositeNode(grammarAccess.getSubCircuitAccess().getConstraintBlockConstraintBlockParserRuleCall_5_0());
            				
            pushFollow(FOLLOW_9);
            lv_constraintBlock_5_0=ruleConstraintBlock();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSubCircuitRule());
            					}
            					set(
            						current,
            						"constraintBlock",
            						lv_constraintBlock_5_0,
            						"org.xtext.example.mydsl.MyDsl.ConstraintBlock");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getSubCircuitAccess().getRightCurlyBracketKeyword_6());
            		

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
    // $ANTLR end "ruleSubCircuit"


    // $ANTLR start "entryRuleSignal"
    // InternalMyDsl.g:296:1: entryRuleSignal returns [EObject current=null] : iv_ruleSignal= ruleSignal EOF ;
    public final EObject entryRuleSignal() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSignal = null;


        try {
            // InternalMyDsl.g:296:47: (iv_ruleSignal= ruleSignal EOF )
            // InternalMyDsl.g:297:2: iv_ruleSignal= ruleSignal EOF
            {
             newCompositeNode(grammarAccess.getSignalRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSignal=ruleSignal();

            state._fsp--;

             current =iv_ruleSignal; 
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
    // $ANTLR end "entryRuleSignal"


    // $ANTLR start "ruleSignal"
    // InternalMyDsl.g:303:1: ruleSignal returns [EObject current=null] : ( ( (lv_Visibility_0_0= ruleEVisibility ) ) ( (lv_Direction_1_0= ruleEDirection ) ) ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= ':' ( (lv_Type_4_0= ruleESignalType ) ) (otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}' )? (otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}' )? otherlv_19= ';' ) ;
    public final EObject ruleSignal() throws RecognitionException {
        EObject current = null;

        Token lv_Name_2_0=null;
        Token otherlv_3=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_7=null;
        Token lv_BitWidth_8_0=null;
        Token otherlv_9=null;
        Token otherlv_10=null;
        Token otherlv_11=null;
        Token otherlv_12=null;
        Token lv_ArraySize_13_0=null;
        Token otherlv_14=null;
        Token otherlv_15=null;
        Token otherlv_16=null;
        Token otherlv_18=null;
        Token otherlv_19=null;
        Enumerator lv_Visibility_0_0 = null;

        Enumerator lv_Direction_1_0 = null;

        Enumerator lv_Type_4_0 = null;

        Enumerator lv_ElementType_17_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:309:2: ( ( ( (lv_Visibility_0_0= ruleEVisibility ) ) ( (lv_Direction_1_0= ruleEDirection ) ) ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= ':' ( (lv_Type_4_0= ruleESignalType ) ) (otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}' )? (otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}' )? otherlv_19= ';' ) )
            // InternalMyDsl.g:310:2: ( ( (lv_Visibility_0_0= ruleEVisibility ) ) ( (lv_Direction_1_0= ruleEDirection ) ) ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= ':' ( (lv_Type_4_0= ruleESignalType ) ) (otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}' )? (otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}' )? otherlv_19= ';' )
            {
            // InternalMyDsl.g:310:2: ( ( (lv_Visibility_0_0= ruleEVisibility ) ) ( (lv_Direction_1_0= ruleEDirection ) ) ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= ':' ( (lv_Type_4_0= ruleESignalType ) ) (otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}' )? (otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}' )? otherlv_19= ';' )
            // InternalMyDsl.g:311:3: ( (lv_Visibility_0_0= ruleEVisibility ) ) ( (lv_Direction_1_0= ruleEDirection ) ) ( (lv_Name_2_0= RULE_ID ) ) otherlv_3= ':' ( (lv_Type_4_0= ruleESignalType ) ) (otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}' )? (otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}' )? otherlv_19= ';'
            {
            // InternalMyDsl.g:311:3: ( (lv_Visibility_0_0= ruleEVisibility ) )
            // InternalMyDsl.g:312:4: (lv_Visibility_0_0= ruleEVisibility )
            {
            // InternalMyDsl.g:312:4: (lv_Visibility_0_0= ruleEVisibility )
            // InternalMyDsl.g:313:5: lv_Visibility_0_0= ruleEVisibility
            {

            					newCompositeNode(grammarAccess.getSignalAccess().getVisibilityEVisibilityEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_10);
            lv_Visibility_0_0=ruleEVisibility();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSignalRule());
            					}
            					set(
            						current,
            						"Visibility",
            						lv_Visibility_0_0,
            						"org.xtext.example.mydsl.MyDsl.EVisibility");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:330:3: ( (lv_Direction_1_0= ruleEDirection ) )
            // InternalMyDsl.g:331:4: (lv_Direction_1_0= ruleEDirection )
            {
            // InternalMyDsl.g:331:4: (lv_Direction_1_0= ruleEDirection )
            // InternalMyDsl.g:332:5: lv_Direction_1_0= ruleEDirection
            {

            					newCompositeNode(grammarAccess.getSignalAccess().getDirectionEDirectionEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_4);
            lv_Direction_1_0=ruleEDirection();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSignalRule());
            					}
            					set(
            						current,
            						"Direction",
            						lv_Direction_1_0,
            						"org.xtext.example.mydsl.MyDsl.EDirection");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:349:3: ( (lv_Name_2_0= RULE_ID ) )
            // InternalMyDsl.g:350:4: (lv_Name_2_0= RULE_ID )
            {
            // InternalMyDsl.g:350:4: (lv_Name_2_0= RULE_ID )
            // InternalMyDsl.g:351:5: lv_Name_2_0= RULE_ID
            {
            lv_Name_2_0=(Token)match(input,RULE_ID,FOLLOW_11); 

            					newLeafNode(lv_Name_2_0, grammarAccess.getSignalAccess().getNameIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSignalRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Name",
            						lv_Name_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,15,FOLLOW_12); 

            			newLeafNode(otherlv_3, grammarAccess.getSignalAccess().getColonKeyword_3());
            		
            // InternalMyDsl.g:371:3: ( (lv_Type_4_0= ruleESignalType ) )
            // InternalMyDsl.g:372:4: (lv_Type_4_0= ruleESignalType )
            {
            // InternalMyDsl.g:372:4: (lv_Type_4_0= ruleESignalType )
            // InternalMyDsl.g:373:5: lv_Type_4_0= ruleESignalType
            {

            					newCompositeNode(grammarAccess.getSignalAccess().getTypeESignalTypeEnumRuleCall_4_0());
            				
            pushFollow(FOLLOW_13);
            lv_Type_4_0=ruleESignalType();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getSignalRule());
            					}
            					set(
            						current,
            						"Type",
            						lv_Type_4_0,
            						"org.xtext.example.mydsl.MyDsl.ESignalType");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:390:3: (otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}' )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==12) ) {
                int LA6_1 = input.LA(2);

                if ( (LA6_1==16) ) {
                    alt6=1;
                }
            }
            switch (alt6) {
                case 1 :
                    // InternalMyDsl.g:391:4: otherlv_5= '{' otherlv_6= 'bitWidth' otherlv_7= ':' ( (lv_BitWidth_8_0= RULE_INT ) ) otherlv_9= '}'
                    {
                    otherlv_5=(Token)match(input,12,FOLLOW_14); 

                    				newLeafNode(otherlv_5, grammarAccess.getSignalAccess().getLeftCurlyBracketKeyword_5_0());
                    			
                    otherlv_6=(Token)match(input,16,FOLLOW_11); 

                    				newLeafNode(otherlv_6, grammarAccess.getSignalAccess().getBitWidthKeyword_5_1());
                    			
                    otherlv_7=(Token)match(input,15,FOLLOW_15); 

                    				newLeafNode(otherlv_7, grammarAccess.getSignalAccess().getColonKeyword_5_2());
                    			
                    // InternalMyDsl.g:403:4: ( (lv_BitWidth_8_0= RULE_INT ) )
                    // InternalMyDsl.g:404:5: (lv_BitWidth_8_0= RULE_INT )
                    {
                    // InternalMyDsl.g:404:5: (lv_BitWidth_8_0= RULE_INT )
                    // InternalMyDsl.g:405:6: lv_BitWidth_8_0= RULE_INT
                    {
                    lv_BitWidth_8_0=(Token)match(input,RULE_INT,FOLLOW_9); 

                    						newLeafNode(lv_BitWidth_8_0, grammarAccess.getSignalAccess().getBitWidthINTTerminalRuleCall_5_3_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSignalRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"BitWidth",
                    							lv_BitWidth_8_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_9=(Token)match(input,13,FOLLOW_13); 

                    				newLeafNode(otherlv_9, grammarAccess.getSignalAccess().getRightCurlyBracketKeyword_5_4());
                    			

                    }
                    break;

            }

            // InternalMyDsl.g:426:3: (otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}' )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==12) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalMyDsl.g:427:4: otherlv_10= '{' otherlv_11= 'size' otherlv_12= ':' ( (lv_ArraySize_13_0= RULE_INT ) ) otherlv_14= ',' otherlv_15= 'elementType' otherlv_16= ':' ( (lv_ElementType_17_0= ruleESignalType ) ) otherlv_18= '}'
                    {
                    otherlv_10=(Token)match(input,12,FOLLOW_16); 

                    				newLeafNode(otherlv_10, grammarAccess.getSignalAccess().getLeftCurlyBracketKeyword_6_0());
                    			
                    otherlv_11=(Token)match(input,17,FOLLOW_11); 

                    				newLeafNode(otherlv_11, grammarAccess.getSignalAccess().getSizeKeyword_6_1());
                    			
                    otherlv_12=(Token)match(input,15,FOLLOW_15); 

                    				newLeafNode(otherlv_12, grammarAccess.getSignalAccess().getColonKeyword_6_2());
                    			
                    // InternalMyDsl.g:439:4: ( (lv_ArraySize_13_0= RULE_INT ) )
                    // InternalMyDsl.g:440:5: (lv_ArraySize_13_0= RULE_INT )
                    {
                    // InternalMyDsl.g:440:5: (lv_ArraySize_13_0= RULE_INT )
                    // InternalMyDsl.g:441:6: lv_ArraySize_13_0= RULE_INT
                    {
                    lv_ArraySize_13_0=(Token)match(input,RULE_INT,FOLLOW_17); 

                    						newLeafNode(lv_ArraySize_13_0, grammarAccess.getSignalAccess().getArraySizeINTTerminalRuleCall_6_3_0());
                    					

                    						if (current==null) {
                    							current = createModelElement(grammarAccess.getSignalRule());
                    						}
                    						setWithLastConsumed(
                    							current,
                    							"ArraySize",
                    							lv_ArraySize_13_0,
                    							"org.eclipse.xtext.common.Terminals.INT");
                    					

                    }


                    }

                    otherlv_14=(Token)match(input,18,FOLLOW_18); 

                    				newLeafNode(otherlv_14, grammarAccess.getSignalAccess().getCommaKeyword_6_4());
                    			
                    otherlv_15=(Token)match(input,19,FOLLOW_11); 

                    				newLeafNode(otherlv_15, grammarAccess.getSignalAccess().getElementTypeKeyword_6_5());
                    			
                    otherlv_16=(Token)match(input,15,FOLLOW_12); 

                    				newLeafNode(otherlv_16, grammarAccess.getSignalAccess().getColonKeyword_6_6());
                    			
                    // InternalMyDsl.g:469:4: ( (lv_ElementType_17_0= ruleESignalType ) )
                    // InternalMyDsl.g:470:5: (lv_ElementType_17_0= ruleESignalType )
                    {
                    // InternalMyDsl.g:470:5: (lv_ElementType_17_0= ruleESignalType )
                    // InternalMyDsl.g:471:6: lv_ElementType_17_0= ruleESignalType
                    {

                    						newCompositeNode(grammarAccess.getSignalAccess().getElementTypeESignalTypeEnumRuleCall_6_7_0());
                    					
                    pushFollow(FOLLOW_9);
                    lv_ElementType_17_0=ruleESignalType();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getSignalRule());
                    						}
                    						set(
                    							current,
                    							"ElementType",
                    							lv_ElementType_17_0,
                    							"org.xtext.example.mydsl.MyDsl.ESignalType");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }

                    otherlv_18=(Token)match(input,13,FOLLOW_19); 

                    				newLeafNode(otherlv_18, grammarAccess.getSignalAccess().getRightCurlyBracketKeyword_6_8());
                    			

                    }
                    break;

            }

            otherlv_19=(Token)match(input,20,FOLLOW_2); 

            			newLeafNode(otherlv_19, grammarAccess.getSignalAccess().getSemicolonKeyword_7());
            		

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
    // $ANTLR end "ruleSignal"


    // $ANTLR start "entryRuleConstraintBlock"
    // InternalMyDsl.g:501:1: entryRuleConstraintBlock returns [EObject current=null] : iv_ruleConstraintBlock= ruleConstraintBlock EOF ;
    public final EObject entryRuleConstraintBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConstraintBlock = null;


        try {
            // InternalMyDsl.g:501:56: (iv_ruleConstraintBlock= ruleConstraintBlock EOF )
            // InternalMyDsl.g:502:2: iv_ruleConstraintBlock= ruleConstraintBlock EOF
            {
             newCompositeNode(grammarAccess.getConstraintBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConstraintBlock=ruleConstraintBlock();

            state._fsp--;

             current =iv_ruleConstraintBlock; 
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
    // $ANTLR end "entryRuleConstraintBlock"


    // $ANTLR start "ruleConstraintBlock"
    // InternalMyDsl.g:508:1: ruleConstraintBlock returns [EObject current=null] : ( () otherlv_1= 'constrain' otherlv_2= '{' ( ( (lv_comparisons_3_0= ruleComparison ) ) | ( (lv_letBindings_4_0= ruleLetBinding ) ) | ( (lv_muxExpressions_5_0= ruleMuxExpression ) ) | ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) ) | ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) ) )* otherlv_8= '}' ) ;
    public final EObject ruleConstraintBlock() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_8=null;
        EObject lv_comparisons_3_0 = null;

        EObject lv_letBindings_4_0 = null;

        EObject lv_muxExpressions_5_0 = null;

        EObject lv_subCircuitCalls_6_0 = null;

        EObject lv_unsafeBlocks_7_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:514:2: ( ( () otherlv_1= 'constrain' otherlv_2= '{' ( ( (lv_comparisons_3_0= ruleComparison ) ) | ( (lv_letBindings_4_0= ruleLetBinding ) ) | ( (lv_muxExpressions_5_0= ruleMuxExpression ) ) | ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) ) | ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) ) )* otherlv_8= '}' ) )
            // InternalMyDsl.g:515:2: ( () otherlv_1= 'constrain' otherlv_2= '{' ( ( (lv_comparisons_3_0= ruleComparison ) ) | ( (lv_letBindings_4_0= ruleLetBinding ) ) | ( (lv_muxExpressions_5_0= ruleMuxExpression ) ) | ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) ) | ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) ) )* otherlv_8= '}' )
            {
            // InternalMyDsl.g:515:2: ( () otherlv_1= 'constrain' otherlv_2= '{' ( ( (lv_comparisons_3_0= ruleComparison ) ) | ( (lv_letBindings_4_0= ruleLetBinding ) ) | ( (lv_muxExpressions_5_0= ruleMuxExpression ) ) | ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) ) | ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) ) )* otherlv_8= '}' )
            // InternalMyDsl.g:516:3: () otherlv_1= 'constrain' otherlv_2= '{' ( ( (lv_comparisons_3_0= ruleComparison ) ) | ( (lv_letBindings_4_0= ruleLetBinding ) ) | ( (lv_muxExpressions_5_0= ruleMuxExpression ) ) | ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) ) | ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) ) )* otherlv_8= '}'
            {
            // InternalMyDsl.g:516:3: ()
            // InternalMyDsl.g:517:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getConstraintBlockAccess().getConstraintBlockAction_0(),
            					current);
            			

            }

            otherlv_1=(Token)match(input,21,FOLLOW_5); 

            			newLeafNode(otherlv_1, grammarAccess.getConstraintBlockAccess().getConstrainKeyword_1());
            		
            otherlv_2=(Token)match(input,12,FOLLOW_20); 

            			newLeafNode(otherlv_2, grammarAccess.getConstraintBlockAccess().getLeftCurlyBracketKeyword_2());
            		
            // InternalMyDsl.g:531:3: ( ( (lv_comparisons_3_0= ruleComparison ) ) | ( (lv_letBindings_4_0= ruleLetBinding ) ) | ( (lv_muxExpressions_5_0= ruleMuxExpression ) ) | ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) ) | ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) ) )*
            loop8:
            do {
                int alt8=6;
                switch ( input.LA(1) ) {
                case RULE_ID:
                    {
                    int LA8_2 = input.LA(2);

                    if ( ((LA8_2>=45 && LA8_2<=49)) ) {
                        alt8=1;
                    }
                    else if ( (LA8_2==25) ) {
                        alt8=4;
                    }


                    }
                    break;
                case 22:
                    {
                    alt8=2;
                    }
                    break;
                case 24:
                    {
                    alt8=3;
                    }
                    break;
                case 27:
                    {
                    alt8=5;
                    }
                    break;

                }

                switch (alt8) {
            	case 1 :
            	    // InternalMyDsl.g:532:4: ( (lv_comparisons_3_0= ruleComparison ) )
            	    {
            	    // InternalMyDsl.g:532:4: ( (lv_comparisons_3_0= ruleComparison ) )
            	    // InternalMyDsl.g:533:5: (lv_comparisons_3_0= ruleComparison )
            	    {
            	    // InternalMyDsl.g:533:5: (lv_comparisons_3_0= ruleComparison )
            	    // InternalMyDsl.g:534:6: lv_comparisons_3_0= ruleComparison
            	    {

            	    						newCompositeNode(grammarAccess.getConstraintBlockAccess().getComparisonsComparisonParserRuleCall_3_0_0());
            	    					
            	    pushFollow(FOLLOW_20);
            	    lv_comparisons_3_0=ruleComparison();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConstraintBlockRule());
            	    						}
            	    						add(
            	    							current,
            	    							"comparisons",
            	    							lv_comparisons_3_0,
            	    							"org.xtext.example.mydsl.MyDsl.Comparison");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 2 :
            	    // InternalMyDsl.g:552:4: ( (lv_letBindings_4_0= ruleLetBinding ) )
            	    {
            	    // InternalMyDsl.g:552:4: ( (lv_letBindings_4_0= ruleLetBinding ) )
            	    // InternalMyDsl.g:553:5: (lv_letBindings_4_0= ruleLetBinding )
            	    {
            	    // InternalMyDsl.g:553:5: (lv_letBindings_4_0= ruleLetBinding )
            	    // InternalMyDsl.g:554:6: lv_letBindings_4_0= ruleLetBinding
            	    {

            	    						newCompositeNode(grammarAccess.getConstraintBlockAccess().getLetBindingsLetBindingParserRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_20);
            	    lv_letBindings_4_0=ruleLetBinding();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConstraintBlockRule());
            	    						}
            	    						add(
            	    							current,
            	    							"letBindings",
            	    							lv_letBindings_4_0,
            	    							"org.xtext.example.mydsl.MyDsl.LetBinding");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 3 :
            	    // InternalMyDsl.g:572:4: ( (lv_muxExpressions_5_0= ruleMuxExpression ) )
            	    {
            	    // InternalMyDsl.g:572:4: ( (lv_muxExpressions_5_0= ruleMuxExpression ) )
            	    // InternalMyDsl.g:573:5: (lv_muxExpressions_5_0= ruleMuxExpression )
            	    {
            	    // InternalMyDsl.g:573:5: (lv_muxExpressions_5_0= ruleMuxExpression )
            	    // InternalMyDsl.g:574:6: lv_muxExpressions_5_0= ruleMuxExpression
            	    {

            	    						newCompositeNode(grammarAccess.getConstraintBlockAccess().getMuxExpressionsMuxExpressionParserRuleCall_3_2_0());
            	    					
            	    pushFollow(FOLLOW_20);
            	    lv_muxExpressions_5_0=ruleMuxExpression();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConstraintBlockRule());
            	    						}
            	    						add(
            	    							current,
            	    							"muxExpressions",
            	    							lv_muxExpressions_5_0,
            	    							"org.xtext.example.mydsl.MyDsl.MuxExpression");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 4 :
            	    // InternalMyDsl.g:592:4: ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) )
            	    {
            	    // InternalMyDsl.g:592:4: ( (lv_subCircuitCalls_6_0= ruleSubCircuitCall ) )
            	    // InternalMyDsl.g:593:5: (lv_subCircuitCalls_6_0= ruleSubCircuitCall )
            	    {
            	    // InternalMyDsl.g:593:5: (lv_subCircuitCalls_6_0= ruleSubCircuitCall )
            	    // InternalMyDsl.g:594:6: lv_subCircuitCalls_6_0= ruleSubCircuitCall
            	    {

            	    						newCompositeNode(grammarAccess.getConstraintBlockAccess().getSubCircuitCallsSubCircuitCallParserRuleCall_3_3_0());
            	    					
            	    pushFollow(FOLLOW_20);
            	    lv_subCircuitCalls_6_0=ruleSubCircuitCall();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConstraintBlockRule());
            	    						}
            	    						add(
            	    							current,
            	    							"subCircuitCalls",
            	    							lv_subCircuitCalls_6_0,
            	    							"org.xtext.example.mydsl.MyDsl.SubCircuitCall");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;
            	case 5 :
            	    // InternalMyDsl.g:612:4: ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) )
            	    {
            	    // InternalMyDsl.g:612:4: ( (lv_unsafeBlocks_7_0= ruleUnsafeBlock ) )
            	    // InternalMyDsl.g:613:5: (lv_unsafeBlocks_7_0= ruleUnsafeBlock )
            	    {
            	    // InternalMyDsl.g:613:5: (lv_unsafeBlocks_7_0= ruleUnsafeBlock )
            	    // InternalMyDsl.g:614:6: lv_unsafeBlocks_7_0= ruleUnsafeBlock
            	    {

            	    						newCompositeNode(grammarAccess.getConstraintBlockAccess().getUnsafeBlocksUnsafeBlockParserRuleCall_3_4_0());
            	    					
            	    pushFollow(FOLLOW_20);
            	    lv_unsafeBlocks_7_0=ruleUnsafeBlock();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getConstraintBlockRule());
            	    						}
            	    						add(
            	    							current,
            	    							"unsafeBlocks",
            	    							lv_unsafeBlocks_7_0,
            	    							"org.xtext.example.mydsl.MyDsl.UnsafeBlock");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            otherlv_8=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getConstraintBlockAccess().getRightCurlyBracketKeyword_4());
            		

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
    // $ANTLR end "ruleConstraintBlock"


    // $ANTLR start "entryRuleComparison"
    // InternalMyDsl.g:640:1: entryRuleComparison returns [EObject current=null] : iv_ruleComparison= ruleComparison EOF ;
    public final EObject entryRuleComparison() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleComparison = null;


        try {
            // InternalMyDsl.g:640:51: (iv_ruleComparison= ruleComparison EOF )
            // InternalMyDsl.g:641:2: iv_ruleComparison= ruleComparison EOF
            {
             newCompositeNode(grammarAccess.getComparisonRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleComparison=ruleComparison();

            state._fsp--;

             current =iv_ruleComparison; 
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
    // $ANTLR end "entryRuleComparison"


    // $ANTLR start "ruleComparison"
    // InternalMyDsl.g:647:1: ruleComparison returns [EObject current=null] : ( ( (lv_Lhs_0_0= RULE_ID ) ) ( (lv_Operation_1_0= ruleEComparisonOperation ) ) ( (lv_Rhs_2_0= ruleRhsValue ) ) otherlv_3= ';' ) ;
    public final EObject ruleComparison() throws RecognitionException {
        EObject current = null;

        Token lv_Lhs_0_0=null;
        Token otherlv_3=null;
        Enumerator lv_Operation_1_0 = null;

        AntlrDatatypeRuleToken lv_Rhs_2_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:653:2: ( ( ( (lv_Lhs_0_0= RULE_ID ) ) ( (lv_Operation_1_0= ruleEComparisonOperation ) ) ( (lv_Rhs_2_0= ruleRhsValue ) ) otherlv_3= ';' ) )
            // InternalMyDsl.g:654:2: ( ( (lv_Lhs_0_0= RULE_ID ) ) ( (lv_Operation_1_0= ruleEComparisonOperation ) ) ( (lv_Rhs_2_0= ruleRhsValue ) ) otherlv_3= ';' )
            {
            // InternalMyDsl.g:654:2: ( ( (lv_Lhs_0_0= RULE_ID ) ) ( (lv_Operation_1_0= ruleEComparisonOperation ) ) ( (lv_Rhs_2_0= ruleRhsValue ) ) otherlv_3= ';' )
            // InternalMyDsl.g:655:3: ( (lv_Lhs_0_0= RULE_ID ) ) ( (lv_Operation_1_0= ruleEComparisonOperation ) ) ( (lv_Rhs_2_0= ruleRhsValue ) ) otherlv_3= ';'
            {
            // InternalMyDsl.g:655:3: ( (lv_Lhs_0_0= RULE_ID ) )
            // InternalMyDsl.g:656:4: (lv_Lhs_0_0= RULE_ID )
            {
            // InternalMyDsl.g:656:4: (lv_Lhs_0_0= RULE_ID )
            // InternalMyDsl.g:657:5: lv_Lhs_0_0= RULE_ID
            {
            lv_Lhs_0_0=(Token)match(input,RULE_ID,FOLLOW_21); 

            					newLeafNode(lv_Lhs_0_0, grammarAccess.getComparisonAccess().getLhsIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getComparisonRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Lhs",
            						lv_Lhs_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            // InternalMyDsl.g:673:3: ( (lv_Operation_1_0= ruleEComparisonOperation ) )
            // InternalMyDsl.g:674:4: (lv_Operation_1_0= ruleEComparisonOperation )
            {
            // InternalMyDsl.g:674:4: (lv_Operation_1_0= ruleEComparisonOperation )
            // InternalMyDsl.g:675:5: lv_Operation_1_0= ruleEComparisonOperation
            {

            					newCompositeNode(grammarAccess.getComparisonAccess().getOperationEComparisonOperationEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_22);
            lv_Operation_1_0=ruleEComparisonOperation();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonRule());
            					}
            					set(
            						current,
            						"Operation",
            						lv_Operation_1_0,
            						"org.xtext.example.mydsl.MyDsl.EComparisonOperation");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalMyDsl.g:692:3: ( (lv_Rhs_2_0= ruleRhsValue ) )
            // InternalMyDsl.g:693:4: (lv_Rhs_2_0= ruleRhsValue )
            {
            // InternalMyDsl.g:693:4: (lv_Rhs_2_0= ruleRhsValue )
            // InternalMyDsl.g:694:5: lv_Rhs_2_0= ruleRhsValue
            {

            					newCompositeNode(grammarAccess.getComparisonAccess().getRhsRhsValueParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_19);
            lv_Rhs_2_0=ruleRhsValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getComparisonRule());
            					}
            					set(
            						current,
            						"Rhs",
            						lv_Rhs_2_0,
            						"org.xtext.example.mydsl.MyDsl.RhsValue");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,20,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getComparisonAccess().getSemicolonKeyword_3());
            		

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
    // $ANTLR end "ruleComparison"


    // $ANTLR start "entryRuleRhsValue"
    // InternalMyDsl.g:719:1: entryRuleRhsValue returns [String current=null] : iv_ruleRhsValue= ruleRhsValue EOF ;
    public final String entryRuleRhsValue() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleRhsValue = null;


        try {
            // InternalMyDsl.g:719:48: (iv_ruleRhsValue= ruleRhsValue EOF )
            // InternalMyDsl.g:720:2: iv_ruleRhsValue= ruleRhsValue EOF
            {
             newCompositeNode(grammarAccess.getRhsValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRhsValue=ruleRhsValue();

            state._fsp--;

             current =iv_ruleRhsValue.getText(); 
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
    // $ANTLR end "entryRuleRhsValue"


    // $ANTLR start "ruleRhsValue"
    // InternalMyDsl.g:726:1: ruleRhsValue returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (this_ID_0= RULE_ID | this_INT_1= RULE_INT ) ;
    public final AntlrDatatypeRuleToken ruleRhsValue() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;
        Token this_INT_1=null;


        	enterRule();

        try {
            // InternalMyDsl.g:732:2: ( (this_ID_0= RULE_ID | this_INT_1= RULE_INT ) )
            // InternalMyDsl.g:733:2: (this_ID_0= RULE_ID | this_INT_1= RULE_INT )
            {
            // InternalMyDsl.g:733:2: (this_ID_0= RULE_ID | this_INT_1= RULE_INT )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==RULE_ID) ) {
                alt9=1;
            }
            else if ( (LA9_0==RULE_INT) ) {
                alt9=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // InternalMyDsl.g:734:3: this_ID_0= RULE_ID
                    {
                    this_ID_0=(Token)match(input,RULE_ID,FOLLOW_2); 

                    			current.merge(this_ID_0);
                    		

                    			newLeafNode(this_ID_0, grammarAccess.getRhsValueAccess().getIDTerminalRuleCall_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:742:3: this_INT_1= RULE_INT
                    {
                    this_INT_1=(Token)match(input,RULE_INT,FOLLOW_2); 

                    			current.merge(this_INT_1);
                    		

                    			newLeafNode(this_INT_1, grammarAccess.getRhsValueAccess().getINTTerminalRuleCall_1());
                    		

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
    // $ANTLR end "ruleRhsValue"


    // $ANTLR start "entryRuleLetBinding"
    // InternalMyDsl.g:753:1: entryRuleLetBinding returns [EObject current=null] : iv_ruleLetBinding= ruleLetBinding EOF ;
    public final EObject entryRuleLetBinding() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLetBinding = null;


        try {
            // InternalMyDsl.g:753:51: (iv_ruleLetBinding= ruleLetBinding EOF )
            // InternalMyDsl.g:754:2: iv_ruleLetBinding= ruleLetBinding EOF
            {
             newCompositeNode(grammarAccess.getLetBindingRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLetBinding=ruleLetBinding();

            state._fsp--;

             current =iv_ruleLetBinding; 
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
    // $ANTLR end "entryRuleLetBinding"


    // $ANTLR start "ruleLetBinding"
    // InternalMyDsl.g:760:1: ruleLetBinding returns [EObject current=null] : (otherlv_0= 'let' ( (lv_Name_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_Value_3_0= RULE_ID ) ) otherlv_4= ';' ) ;
    public final EObject ruleLetBinding() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_Name_1_0=null;
        Token otherlv_2=null;
        Token lv_Value_3_0=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalMyDsl.g:766:2: ( (otherlv_0= 'let' ( (lv_Name_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_Value_3_0= RULE_ID ) ) otherlv_4= ';' ) )
            // InternalMyDsl.g:767:2: (otherlv_0= 'let' ( (lv_Name_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_Value_3_0= RULE_ID ) ) otherlv_4= ';' )
            {
            // InternalMyDsl.g:767:2: (otherlv_0= 'let' ( (lv_Name_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_Value_3_0= RULE_ID ) ) otherlv_4= ';' )
            // InternalMyDsl.g:768:3: otherlv_0= 'let' ( (lv_Name_1_0= RULE_ID ) ) otherlv_2= '=' ( (lv_Value_3_0= RULE_ID ) ) otherlv_4= ';'
            {
            otherlv_0=(Token)match(input,22,FOLLOW_4); 

            			newLeafNode(otherlv_0, grammarAccess.getLetBindingAccess().getLetKeyword_0());
            		
            // InternalMyDsl.g:772:3: ( (lv_Name_1_0= RULE_ID ) )
            // InternalMyDsl.g:773:4: (lv_Name_1_0= RULE_ID )
            {
            // InternalMyDsl.g:773:4: (lv_Name_1_0= RULE_ID )
            // InternalMyDsl.g:774:5: lv_Name_1_0= RULE_ID
            {
            lv_Name_1_0=(Token)match(input,RULE_ID,FOLLOW_23); 

            					newLeafNode(lv_Name_1_0, grammarAccess.getLetBindingAccess().getNameIDTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLetBindingRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Name",
            						lv_Name_1_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_2=(Token)match(input,23,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getLetBindingAccess().getEqualsSignKeyword_2());
            		
            // InternalMyDsl.g:794:3: ( (lv_Value_3_0= RULE_ID ) )
            // InternalMyDsl.g:795:4: (lv_Value_3_0= RULE_ID )
            {
            // InternalMyDsl.g:795:4: (lv_Value_3_0= RULE_ID )
            // InternalMyDsl.g:796:5: lv_Value_3_0= RULE_ID
            {
            lv_Value_3_0=(Token)match(input,RULE_ID,FOLLOW_19); 

            					newLeafNode(lv_Value_3_0, grammarAccess.getLetBindingAccess().getValueIDTerminalRuleCall_3_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLetBindingRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Value",
            						lv_Value_3_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_4=(Token)match(input,20,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getLetBindingAccess().getSemicolonKeyword_4());
            		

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
    // $ANTLR end "ruleLetBinding"


    // $ANTLR start "entryRuleMuxExpression"
    // InternalMyDsl.g:820:1: entryRuleMuxExpression returns [EObject current=null] : iv_ruleMuxExpression= ruleMuxExpression EOF ;
    public final EObject entryRuleMuxExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleMuxExpression = null;


        try {
            // InternalMyDsl.g:820:54: (iv_ruleMuxExpression= ruleMuxExpression EOF )
            // InternalMyDsl.g:821:2: iv_ruleMuxExpression= ruleMuxExpression EOF
            {
             newCompositeNode(grammarAccess.getMuxExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleMuxExpression=ruleMuxExpression();

            state._fsp--;

             current =iv_ruleMuxExpression; 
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
    // $ANTLR end "entryRuleMuxExpression"


    // $ANTLR start "ruleMuxExpression"
    // InternalMyDsl.g:827:1: ruleMuxExpression returns [EObject current=null] : (otherlv_0= 'mux' otherlv_1= '(' ( (lv_Condition_2_0= RULE_ID ) ) otherlv_3= ',' ( (lv_TrueBranch_4_0= RULE_ID ) ) otherlv_5= ',' ( (lv_FalseBranch_6_0= RULE_ID ) ) otherlv_7= ')' otherlv_8= ';' ) ;
    public final EObject ruleMuxExpression() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_Condition_2_0=null;
        Token otherlv_3=null;
        Token lv_TrueBranch_4_0=null;
        Token otherlv_5=null;
        Token lv_FalseBranch_6_0=null;
        Token otherlv_7=null;
        Token otherlv_8=null;


        	enterRule();

        try {
            // InternalMyDsl.g:833:2: ( (otherlv_0= 'mux' otherlv_1= '(' ( (lv_Condition_2_0= RULE_ID ) ) otherlv_3= ',' ( (lv_TrueBranch_4_0= RULE_ID ) ) otherlv_5= ',' ( (lv_FalseBranch_6_0= RULE_ID ) ) otherlv_7= ')' otherlv_8= ';' ) )
            // InternalMyDsl.g:834:2: (otherlv_0= 'mux' otherlv_1= '(' ( (lv_Condition_2_0= RULE_ID ) ) otherlv_3= ',' ( (lv_TrueBranch_4_0= RULE_ID ) ) otherlv_5= ',' ( (lv_FalseBranch_6_0= RULE_ID ) ) otherlv_7= ')' otherlv_8= ';' )
            {
            // InternalMyDsl.g:834:2: (otherlv_0= 'mux' otherlv_1= '(' ( (lv_Condition_2_0= RULE_ID ) ) otherlv_3= ',' ( (lv_TrueBranch_4_0= RULE_ID ) ) otherlv_5= ',' ( (lv_FalseBranch_6_0= RULE_ID ) ) otherlv_7= ')' otherlv_8= ';' )
            // InternalMyDsl.g:835:3: otherlv_0= 'mux' otherlv_1= '(' ( (lv_Condition_2_0= RULE_ID ) ) otherlv_3= ',' ( (lv_TrueBranch_4_0= RULE_ID ) ) otherlv_5= ',' ( (lv_FalseBranch_6_0= RULE_ID ) ) otherlv_7= ')' otherlv_8= ';'
            {
            otherlv_0=(Token)match(input,24,FOLLOW_24); 

            			newLeafNode(otherlv_0, grammarAccess.getMuxExpressionAccess().getMuxKeyword_0());
            		
            otherlv_1=(Token)match(input,25,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getMuxExpressionAccess().getLeftParenthesisKeyword_1());
            		
            // InternalMyDsl.g:843:3: ( (lv_Condition_2_0= RULE_ID ) )
            // InternalMyDsl.g:844:4: (lv_Condition_2_0= RULE_ID )
            {
            // InternalMyDsl.g:844:4: (lv_Condition_2_0= RULE_ID )
            // InternalMyDsl.g:845:5: lv_Condition_2_0= RULE_ID
            {
            lv_Condition_2_0=(Token)match(input,RULE_ID,FOLLOW_17); 

            					newLeafNode(lv_Condition_2_0, grammarAccess.getMuxExpressionAccess().getConditionIDTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMuxExpressionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Condition",
            						lv_Condition_2_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_3=(Token)match(input,18,FOLLOW_4); 

            			newLeafNode(otherlv_3, grammarAccess.getMuxExpressionAccess().getCommaKeyword_3());
            		
            // InternalMyDsl.g:865:3: ( (lv_TrueBranch_4_0= RULE_ID ) )
            // InternalMyDsl.g:866:4: (lv_TrueBranch_4_0= RULE_ID )
            {
            // InternalMyDsl.g:866:4: (lv_TrueBranch_4_0= RULE_ID )
            // InternalMyDsl.g:867:5: lv_TrueBranch_4_0= RULE_ID
            {
            lv_TrueBranch_4_0=(Token)match(input,RULE_ID,FOLLOW_17); 

            					newLeafNode(lv_TrueBranch_4_0, grammarAccess.getMuxExpressionAccess().getTrueBranchIDTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMuxExpressionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"TrueBranch",
            						lv_TrueBranch_4_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_5=(Token)match(input,18,FOLLOW_4); 

            			newLeafNode(otherlv_5, grammarAccess.getMuxExpressionAccess().getCommaKeyword_5());
            		
            // InternalMyDsl.g:887:3: ( (lv_FalseBranch_6_0= RULE_ID ) )
            // InternalMyDsl.g:888:4: (lv_FalseBranch_6_0= RULE_ID )
            {
            // InternalMyDsl.g:888:4: (lv_FalseBranch_6_0= RULE_ID )
            // InternalMyDsl.g:889:5: lv_FalseBranch_6_0= RULE_ID
            {
            lv_FalseBranch_6_0=(Token)match(input,RULE_ID,FOLLOW_25); 

            					newLeafNode(lv_FalseBranch_6_0, grammarAccess.getMuxExpressionAccess().getFalseBranchIDTerminalRuleCall_6_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getMuxExpressionRule());
            					}
            					setWithLastConsumed(
            						current,
            						"FalseBranch",
            						lv_FalseBranch_6_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_7=(Token)match(input,26,FOLLOW_19); 

            			newLeafNode(otherlv_7, grammarAccess.getMuxExpressionAccess().getRightParenthesisKeyword_7());
            		
            otherlv_8=(Token)match(input,20,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getMuxExpressionAccess().getSemicolonKeyword_8());
            		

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
    // $ANTLR end "ruleMuxExpression"


    // $ANTLR start "entryRuleSubCircuitCall"
    // InternalMyDsl.g:917:1: entryRuleSubCircuitCall returns [EObject current=null] : iv_ruleSubCircuitCall= ruleSubCircuitCall EOF ;
    public final EObject entryRuleSubCircuitCall() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSubCircuitCall = null;


        try {
            // InternalMyDsl.g:917:55: (iv_ruleSubCircuitCall= ruleSubCircuitCall EOF )
            // InternalMyDsl.g:918:2: iv_ruleSubCircuitCall= ruleSubCircuitCall EOF
            {
             newCompositeNode(grammarAccess.getSubCircuitCallRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSubCircuitCall=ruleSubCircuitCall();

            state._fsp--;

             current =iv_ruleSubCircuitCall; 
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
    // $ANTLR end "entryRuleSubCircuitCall"


    // $ANTLR start "ruleSubCircuitCall"
    // InternalMyDsl.g:924:1: ruleSubCircuitCall returns [EObject current=null] : ( ( (lv_TargetName_0_0= RULE_ID ) ) otherlv_1= '(' otherlv_2= ')' otherlv_3= ';' ) ;
    public final EObject ruleSubCircuitCall() throws RecognitionException {
        EObject current = null;

        Token lv_TargetName_0_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;


        	enterRule();

        try {
            // InternalMyDsl.g:930:2: ( ( ( (lv_TargetName_0_0= RULE_ID ) ) otherlv_1= '(' otherlv_2= ')' otherlv_3= ';' ) )
            // InternalMyDsl.g:931:2: ( ( (lv_TargetName_0_0= RULE_ID ) ) otherlv_1= '(' otherlv_2= ')' otherlv_3= ';' )
            {
            // InternalMyDsl.g:931:2: ( ( (lv_TargetName_0_0= RULE_ID ) ) otherlv_1= '(' otherlv_2= ')' otherlv_3= ';' )
            // InternalMyDsl.g:932:3: ( (lv_TargetName_0_0= RULE_ID ) ) otherlv_1= '(' otherlv_2= ')' otherlv_3= ';'
            {
            // InternalMyDsl.g:932:3: ( (lv_TargetName_0_0= RULE_ID ) )
            // InternalMyDsl.g:933:4: (lv_TargetName_0_0= RULE_ID )
            {
            // InternalMyDsl.g:933:4: (lv_TargetName_0_0= RULE_ID )
            // InternalMyDsl.g:934:5: lv_TargetName_0_0= RULE_ID
            {
            lv_TargetName_0_0=(Token)match(input,RULE_ID,FOLLOW_24); 

            					newLeafNode(lv_TargetName_0_0, grammarAccess.getSubCircuitCallAccess().getTargetNameIDTerminalRuleCall_0_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getSubCircuitCallRule());
            					}
            					setWithLastConsumed(
            						current,
            						"TargetName",
            						lv_TargetName_0_0,
            						"org.eclipse.xtext.common.Terminals.ID");
            				

            }


            }

            otherlv_1=(Token)match(input,25,FOLLOW_25); 

            			newLeafNode(otherlv_1, grammarAccess.getSubCircuitCallAccess().getLeftParenthesisKeyword_1());
            		
            otherlv_2=(Token)match(input,26,FOLLOW_19); 

            			newLeafNode(otherlv_2, grammarAccess.getSubCircuitCallAccess().getRightParenthesisKeyword_2());
            		
            otherlv_3=(Token)match(input,20,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getSubCircuitCallAccess().getSemicolonKeyword_3());
            		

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
    // $ANTLR end "ruleSubCircuitCall"


    // $ANTLR start "entryRuleUnsafeBlock"
    // InternalMyDsl.g:966:1: entryRuleUnsafeBlock returns [EObject current=null] : iv_ruleUnsafeBlock= ruleUnsafeBlock EOF ;
    public final EObject entryRuleUnsafeBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUnsafeBlock = null;


        try {
            // InternalMyDsl.g:966:52: (iv_ruleUnsafeBlock= ruleUnsafeBlock EOF )
            // InternalMyDsl.g:967:2: iv_ruleUnsafeBlock= ruleUnsafeBlock EOF
            {
             newCompositeNode(grammarAccess.getUnsafeBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleUnsafeBlock=ruleUnsafeBlock();

            state._fsp--;

             current =iv_ruleUnsafeBlock; 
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
    // $ANTLR end "entryRuleUnsafeBlock"


    // $ANTLR start "ruleUnsafeBlock"
    // InternalMyDsl.g:973:1: ruleUnsafeBlock returns [EObject current=null] : (otherlv_0= 'unsafe' otherlv_1= '{' otherlv_2= '@reason' otherlv_3= ':' ( (lv_Reason_4_0= RULE_STRING ) ) otherlv_5= '}' ) ;
    public final EObject ruleUnsafeBlock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_Reason_4_0=null;
        Token otherlv_5=null;


        	enterRule();

        try {
            // InternalMyDsl.g:979:2: ( (otherlv_0= 'unsafe' otherlv_1= '{' otherlv_2= '@reason' otherlv_3= ':' ( (lv_Reason_4_0= RULE_STRING ) ) otherlv_5= '}' ) )
            // InternalMyDsl.g:980:2: (otherlv_0= 'unsafe' otherlv_1= '{' otherlv_2= '@reason' otherlv_3= ':' ( (lv_Reason_4_0= RULE_STRING ) ) otherlv_5= '}' )
            {
            // InternalMyDsl.g:980:2: (otherlv_0= 'unsafe' otherlv_1= '{' otherlv_2= '@reason' otherlv_3= ':' ( (lv_Reason_4_0= RULE_STRING ) ) otherlv_5= '}' )
            // InternalMyDsl.g:981:3: otherlv_0= 'unsafe' otherlv_1= '{' otherlv_2= '@reason' otherlv_3= ':' ( (lv_Reason_4_0= RULE_STRING ) ) otherlv_5= '}'
            {
            otherlv_0=(Token)match(input,27,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getUnsafeBlockAccess().getUnsafeKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_26); 

            			newLeafNode(otherlv_1, grammarAccess.getUnsafeBlockAccess().getLeftCurlyBracketKeyword_1());
            		
            otherlv_2=(Token)match(input,28,FOLLOW_11); 

            			newLeafNode(otherlv_2, grammarAccess.getUnsafeBlockAccess().getReasonKeyword_2());
            		
            otherlv_3=(Token)match(input,15,FOLLOW_27); 

            			newLeafNode(otherlv_3, grammarAccess.getUnsafeBlockAccess().getColonKeyword_3());
            		
            // InternalMyDsl.g:997:3: ( (lv_Reason_4_0= RULE_STRING ) )
            // InternalMyDsl.g:998:4: (lv_Reason_4_0= RULE_STRING )
            {
            // InternalMyDsl.g:998:4: (lv_Reason_4_0= RULE_STRING )
            // InternalMyDsl.g:999:5: lv_Reason_4_0= RULE_STRING
            {
            lv_Reason_4_0=(Token)match(input,RULE_STRING,FOLLOW_9); 

            					newLeafNode(lv_Reason_4_0, grammarAccess.getUnsafeBlockAccess().getReasonSTRINGTerminalRuleCall_4_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getUnsafeBlockRule());
            					}
            					setWithLastConsumed(
            						current,
            						"Reason",
            						lv_Reason_4_0,
            						"org.eclipse.xtext.common.Terminals.STRING");
            				

            }


            }

            otherlv_5=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getUnsafeBlockAccess().getRightCurlyBracketKeyword_5());
            		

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
    // $ANTLR end "ruleUnsafeBlock"


    // $ANTLR start "entryRuleCircuitAnnotation"
    // InternalMyDsl.g:1023:1: entryRuleCircuitAnnotation returns [EObject current=null] : iv_ruleCircuitAnnotation= ruleCircuitAnnotation EOF ;
    public final EObject entryRuleCircuitAnnotation() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCircuitAnnotation = null;


        try {
            // InternalMyDsl.g:1023:58: (iv_ruleCircuitAnnotation= ruleCircuitAnnotation EOF )
            // InternalMyDsl.g:1024:2: iv_ruleCircuitAnnotation= ruleCircuitAnnotation EOF
            {
             newCompositeNode(grammarAccess.getCircuitAnnotationRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCircuitAnnotation=ruleCircuitAnnotation();

            state._fsp--;

             current =iv_ruleCircuitAnnotation; 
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
    // $ANTLR end "entryRuleCircuitAnnotation"


    // $ANTLR start "ruleCircuitAnnotation"
    // InternalMyDsl.g:1030:1: ruleCircuitAnnotation returns [EObject current=null] : ( () ( (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' ) | (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' ) ) ) ;
    public final EObject ruleCircuitAnnotation() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Enumerator lv_Curve_3_0 = null;

        Enumerator lv_HashFunction_7_0 = null;



        	enterRule();

        try {
            // InternalMyDsl.g:1036:2: ( ( () ( (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' ) | (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' ) ) ) )
            // InternalMyDsl.g:1037:2: ( () ( (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' ) | (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' ) ) )
            {
            // InternalMyDsl.g:1037:2: ( () ( (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' ) | (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' ) ) )
            // InternalMyDsl.g:1038:3: () ( (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' ) | (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' ) )
            {
            // InternalMyDsl.g:1038:3: ()
            // InternalMyDsl.g:1039:4: 
            {

            				current = forceCreateModelElement(
            					grammarAccess.getCircuitAnnotationAccess().getAnnotationAction_0(),
            					current);
            			

            }

            // InternalMyDsl.g:1045:3: ( (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' ) | (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==29) ) {
                alt10=1;
            }
            else if ( (LA10_0==30) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalMyDsl.g:1046:4: (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' )
                    {
                    // InternalMyDsl.g:1046:4: (otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')' )
                    // InternalMyDsl.g:1047:5: otherlv_1= '@curve' otherlv_2= '(' ( (lv_Curve_3_0= ruleECurve ) ) otherlv_4= ')'
                    {
                    otherlv_1=(Token)match(input,29,FOLLOW_24); 

                    					newLeafNode(otherlv_1, grammarAccess.getCircuitAnnotationAccess().getCurveKeyword_1_0_0());
                    				
                    otherlv_2=(Token)match(input,25,FOLLOW_28); 

                    					newLeafNode(otherlv_2, grammarAccess.getCircuitAnnotationAccess().getLeftParenthesisKeyword_1_0_1());
                    				
                    // InternalMyDsl.g:1055:5: ( (lv_Curve_3_0= ruleECurve ) )
                    // InternalMyDsl.g:1056:6: (lv_Curve_3_0= ruleECurve )
                    {
                    // InternalMyDsl.g:1056:6: (lv_Curve_3_0= ruleECurve )
                    // InternalMyDsl.g:1057:7: lv_Curve_3_0= ruleECurve
                    {

                    							newCompositeNode(grammarAccess.getCircuitAnnotationAccess().getCurveECurveEnumRuleCall_1_0_2_0());
                    						
                    pushFollow(FOLLOW_25);
                    lv_Curve_3_0=ruleECurve();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getCircuitAnnotationRule());
                    							}
                    							set(
                    								current,
                    								"Curve",
                    								lv_Curve_3_0,
                    								"org.xtext.example.mydsl.MyDsl.ECurve");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_4=(Token)match(input,26,FOLLOW_2); 

                    					newLeafNode(otherlv_4, grammarAccess.getCircuitAnnotationAccess().getRightParenthesisKeyword_1_0_3());
                    				

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1080:4: (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' )
                    {
                    // InternalMyDsl.g:1080:4: (otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')' )
                    // InternalMyDsl.g:1081:5: otherlv_5= '@hash' otherlv_6= '(' ( (lv_HashFunction_7_0= ruleEHashFunction ) ) otherlv_8= ')'
                    {
                    otherlv_5=(Token)match(input,30,FOLLOW_24); 

                    					newLeafNode(otherlv_5, grammarAccess.getCircuitAnnotationAccess().getHashKeyword_1_1_0());
                    				
                    otherlv_6=(Token)match(input,25,FOLLOW_29); 

                    					newLeafNode(otherlv_6, grammarAccess.getCircuitAnnotationAccess().getLeftParenthesisKeyword_1_1_1());
                    				
                    // InternalMyDsl.g:1089:5: ( (lv_HashFunction_7_0= ruleEHashFunction ) )
                    // InternalMyDsl.g:1090:6: (lv_HashFunction_7_0= ruleEHashFunction )
                    {
                    // InternalMyDsl.g:1090:6: (lv_HashFunction_7_0= ruleEHashFunction )
                    // InternalMyDsl.g:1091:7: lv_HashFunction_7_0= ruleEHashFunction
                    {

                    							newCompositeNode(grammarAccess.getCircuitAnnotationAccess().getHashFunctionEHashFunctionEnumRuleCall_1_1_2_0());
                    						
                    pushFollow(FOLLOW_25);
                    lv_HashFunction_7_0=ruleEHashFunction();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getCircuitAnnotationRule());
                    							}
                    							set(
                    								current,
                    								"HashFunction",
                    								lv_HashFunction_7_0,
                    								"org.xtext.example.mydsl.MyDsl.EHashFunction");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    otherlv_8=(Token)match(input,26,FOLLOW_2); 

                    					newLeafNode(otherlv_8, grammarAccess.getCircuitAnnotationAccess().getRightParenthesisKeyword_1_1_3());
                    				

                    }


                    }
                    break;

            }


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
    // $ANTLR end "ruleCircuitAnnotation"


    // $ANTLR start "ruleEVisibility"
    // InternalMyDsl.g:1118:1: ruleEVisibility returns [Enumerator current=null] : ( (enumLiteral_0= 'private' ) | (enumLiteral_1= 'public' ) ) ;
    public final Enumerator ruleEVisibility() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1124:2: ( ( (enumLiteral_0= 'private' ) | (enumLiteral_1= 'public' ) ) )
            // InternalMyDsl.g:1125:2: ( (enumLiteral_0= 'private' ) | (enumLiteral_1= 'public' ) )
            {
            // InternalMyDsl.g:1125:2: ( (enumLiteral_0= 'private' ) | (enumLiteral_1= 'public' ) )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==31) ) {
                alt11=1;
            }
            else if ( (LA11_0==32) ) {
                alt11=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalMyDsl.g:1126:3: (enumLiteral_0= 'private' )
                    {
                    // InternalMyDsl.g:1126:3: (enumLiteral_0= 'private' )
                    // InternalMyDsl.g:1127:4: enumLiteral_0= 'private'
                    {
                    enumLiteral_0=(Token)match(input,31,FOLLOW_2); 

                    				current = grammarAccess.getEVisibilityAccess().getPrivateEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEVisibilityAccess().getPrivateEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1134:3: (enumLiteral_1= 'public' )
                    {
                    // InternalMyDsl.g:1134:3: (enumLiteral_1= 'public' )
                    // InternalMyDsl.g:1135:4: enumLiteral_1= 'public'
                    {
                    enumLiteral_1=(Token)match(input,32,FOLLOW_2); 

                    				current = grammarAccess.getEVisibilityAccess().getPublicEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEVisibilityAccess().getPublicEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleEVisibility"


    // $ANTLR start "ruleEDirection"
    // InternalMyDsl.g:1145:1: ruleEDirection returns [Enumerator current=null] : ( (enumLiteral_0= 'input' ) | (enumLiteral_1= 'output' ) | (enumLiteral_2= 'inter' ) ) ;
    public final Enumerator ruleEDirection() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1151:2: ( ( (enumLiteral_0= 'input' ) | (enumLiteral_1= 'output' ) | (enumLiteral_2= 'inter' ) ) )
            // InternalMyDsl.g:1152:2: ( (enumLiteral_0= 'input' ) | (enumLiteral_1= 'output' ) | (enumLiteral_2= 'inter' ) )
            {
            // InternalMyDsl.g:1152:2: ( (enumLiteral_0= 'input' ) | (enumLiteral_1= 'output' ) | (enumLiteral_2= 'inter' ) )
            int alt12=3;
            switch ( input.LA(1) ) {
            case 33:
                {
                alt12=1;
                }
                break;
            case 34:
                {
                alt12=2;
                }
                break;
            case 35:
                {
                alt12=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }

            switch (alt12) {
                case 1 :
                    // InternalMyDsl.g:1153:3: (enumLiteral_0= 'input' )
                    {
                    // InternalMyDsl.g:1153:3: (enumLiteral_0= 'input' )
                    // InternalMyDsl.g:1154:4: enumLiteral_0= 'input'
                    {
                    enumLiteral_0=(Token)match(input,33,FOLLOW_2); 

                    				current = grammarAccess.getEDirectionAccess().getInputEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEDirectionAccess().getInputEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1161:3: (enumLiteral_1= 'output' )
                    {
                    // InternalMyDsl.g:1161:3: (enumLiteral_1= 'output' )
                    // InternalMyDsl.g:1162:4: enumLiteral_1= 'output'
                    {
                    enumLiteral_1=(Token)match(input,34,FOLLOW_2); 

                    				current = grammarAccess.getEDirectionAccess().getOutputEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEDirectionAccess().getOutputEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:1169:3: (enumLiteral_2= 'inter' )
                    {
                    // InternalMyDsl.g:1169:3: (enumLiteral_2= 'inter' )
                    // InternalMyDsl.g:1170:4: enumLiteral_2= 'inter'
                    {
                    enumLiteral_2=(Token)match(input,35,FOLLOW_2); 

                    				current = grammarAccess.getEDirectionAccess().getIntermediateEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getEDirectionAccess().getIntermediateEnumLiteralDeclaration_2());
                    			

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
    // $ANTLR end "ruleEDirection"


    // $ANTLR start "ruleESignalType"
    // InternalMyDsl.g:1180:1: ruleESignalType returns [Enumerator current=null] : ( (enumLiteral_0= 'u8' ) | (enumLiteral_1= 'u16' ) | (enumLiteral_2= 'u32' ) | (enumLiteral_3= 'u64' ) | (enumLiteral_4= 'u128' ) | (enumLiteral_5= 'bool' ) | (enumLiteral_6= 'Field' ) | (enumLiteral_7= 'Bits' ) | (enumLiteral_8= 'Array' ) ) ;
    public final Enumerator ruleESignalType() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1186:2: ( ( (enumLiteral_0= 'u8' ) | (enumLiteral_1= 'u16' ) | (enumLiteral_2= 'u32' ) | (enumLiteral_3= 'u64' ) | (enumLiteral_4= 'u128' ) | (enumLiteral_5= 'bool' ) | (enumLiteral_6= 'Field' ) | (enumLiteral_7= 'Bits' ) | (enumLiteral_8= 'Array' ) ) )
            // InternalMyDsl.g:1187:2: ( (enumLiteral_0= 'u8' ) | (enumLiteral_1= 'u16' ) | (enumLiteral_2= 'u32' ) | (enumLiteral_3= 'u64' ) | (enumLiteral_4= 'u128' ) | (enumLiteral_5= 'bool' ) | (enumLiteral_6= 'Field' ) | (enumLiteral_7= 'Bits' ) | (enumLiteral_8= 'Array' ) )
            {
            // InternalMyDsl.g:1187:2: ( (enumLiteral_0= 'u8' ) | (enumLiteral_1= 'u16' ) | (enumLiteral_2= 'u32' ) | (enumLiteral_3= 'u64' ) | (enumLiteral_4= 'u128' ) | (enumLiteral_5= 'bool' ) | (enumLiteral_6= 'Field' ) | (enumLiteral_7= 'Bits' ) | (enumLiteral_8= 'Array' ) )
            int alt13=9;
            switch ( input.LA(1) ) {
            case 36:
                {
                alt13=1;
                }
                break;
            case 37:
                {
                alt13=2;
                }
                break;
            case 38:
                {
                alt13=3;
                }
                break;
            case 39:
                {
                alt13=4;
                }
                break;
            case 40:
                {
                alt13=5;
                }
                break;
            case 41:
                {
                alt13=6;
                }
                break;
            case 42:
                {
                alt13=7;
                }
                break;
            case 43:
                {
                alt13=8;
                }
                break;
            case 44:
                {
                alt13=9;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }

            switch (alt13) {
                case 1 :
                    // InternalMyDsl.g:1188:3: (enumLiteral_0= 'u8' )
                    {
                    // InternalMyDsl.g:1188:3: (enumLiteral_0= 'u8' )
                    // InternalMyDsl.g:1189:4: enumLiteral_0= 'u8'
                    {
                    enumLiteral_0=(Token)match(input,36,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getU8EnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getESignalTypeAccess().getU8EnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1196:3: (enumLiteral_1= 'u16' )
                    {
                    // InternalMyDsl.g:1196:3: (enumLiteral_1= 'u16' )
                    // InternalMyDsl.g:1197:4: enumLiteral_1= 'u16'
                    {
                    enumLiteral_1=(Token)match(input,37,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getU16EnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getESignalTypeAccess().getU16EnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:1204:3: (enumLiteral_2= 'u32' )
                    {
                    // InternalMyDsl.g:1204:3: (enumLiteral_2= 'u32' )
                    // InternalMyDsl.g:1205:4: enumLiteral_2= 'u32'
                    {
                    enumLiteral_2=(Token)match(input,38,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getU32EnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getESignalTypeAccess().getU32EnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalMyDsl.g:1212:3: (enumLiteral_3= 'u64' )
                    {
                    // InternalMyDsl.g:1212:3: (enumLiteral_3= 'u64' )
                    // InternalMyDsl.g:1213:4: enumLiteral_3= 'u64'
                    {
                    enumLiteral_3=(Token)match(input,39,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getU64EnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getESignalTypeAccess().getU64EnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalMyDsl.g:1220:3: (enumLiteral_4= 'u128' )
                    {
                    // InternalMyDsl.g:1220:3: (enumLiteral_4= 'u128' )
                    // InternalMyDsl.g:1221:4: enumLiteral_4= 'u128'
                    {
                    enumLiteral_4=(Token)match(input,40,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getU128EnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getESignalTypeAccess().getU128EnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalMyDsl.g:1228:3: (enumLiteral_5= 'bool' )
                    {
                    // InternalMyDsl.g:1228:3: (enumLiteral_5= 'bool' )
                    // InternalMyDsl.g:1229:4: enumLiteral_5= 'bool'
                    {
                    enumLiteral_5=(Token)match(input,41,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getBooleanEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getESignalTypeAccess().getBooleanEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalMyDsl.g:1236:3: (enumLiteral_6= 'Field' )
                    {
                    // InternalMyDsl.g:1236:3: (enumLiteral_6= 'Field' )
                    // InternalMyDsl.g:1237:4: enumLiteral_6= 'Field'
                    {
                    enumLiteral_6=(Token)match(input,42,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getFieldEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getESignalTypeAccess().getFieldEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;
                case 8 :
                    // InternalMyDsl.g:1244:3: (enumLiteral_7= 'Bits' )
                    {
                    // InternalMyDsl.g:1244:3: (enumLiteral_7= 'Bits' )
                    // InternalMyDsl.g:1245:4: enumLiteral_7= 'Bits'
                    {
                    enumLiteral_7=(Token)match(input,43,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getBitsEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_7, grammarAccess.getESignalTypeAccess().getBitsEnumLiteralDeclaration_7());
                    			

                    }


                    }
                    break;
                case 9 :
                    // InternalMyDsl.g:1252:3: (enumLiteral_8= 'Array' )
                    {
                    // InternalMyDsl.g:1252:3: (enumLiteral_8= 'Array' )
                    // InternalMyDsl.g:1253:4: enumLiteral_8= 'Array'
                    {
                    enumLiteral_8=(Token)match(input,44,FOLLOW_2); 

                    				current = grammarAccess.getESignalTypeAccess().getArrayEnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_8, grammarAccess.getESignalTypeAccess().getArrayEnumLiteralDeclaration_8());
                    			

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
    // $ANTLR end "ruleESignalType"


    // $ANTLR start "ruleEComparisonOperation"
    // InternalMyDsl.g:1263:1: ruleEComparisonOperation returns [Enumerator current=null] : ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '>=' ) | (enumLiteral_3= '<' ) | (enumLiteral_4= '<=' ) ) ;
    public final Enumerator ruleEComparisonOperation() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1269:2: ( ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '>=' ) | (enumLiteral_3= '<' ) | (enumLiteral_4= '<=' ) ) )
            // InternalMyDsl.g:1270:2: ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '>=' ) | (enumLiteral_3= '<' ) | (enumLiteral_4= '<=' ) )
            {
            // InternalMyDsl.g:1270:2: ( (enumLiteral_0= '==' ) | (enumLiteral_1= '>' ) | (enumLiteral_2= '>=' ) | (enumLiteral_3= '<' ) | (enumLiteral_4= '<=' ) )
            int alt14=5;
            switch ( input.LA(1) ) {
            case 45:
                {
                alt14=1;
                }
                break;
            case 46:
                {
                alt14=2;
                }
                break;
            case 47:
                {
                alt14=3;
                }
                break;
            case 48:
                {
                alt14=4;
                }
                break;
            case 49:
                {
                alt14=5;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }

            switch (alt14) {
                case 1 :
                    // InternalMyDsl.g:1271:3: (enumLiteral_0= '==' )
                    {
                    // InternalMyDsl.g:1271:3: (enumLiteral_0= '==' )
                    // InternalMyDsl.g:1272:4: enumLiteral_0= '=='
                    {
                    enumLiteral_0=(Token)match(input,45,FOLLOW_2); 

                    				current = grammarAccess.getEComparisonOperationAccess().getEqEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEComparisonOperationAccess().getEqEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1279:3: (enumLiteral_1= '>' )
                    {
                    // InternalMyDsl.g:1279:3: (enumLiteral_1= '>' )
                    // InternalMyDsl.g:1280:4: enumLiteral_1= '>'
                    {
                    enumLiteral_1=(Token)match(input,46,FOLLOW_2); 

                    				current = grammarAccess.getEComparisonOperationAccess().getGtEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEComparisonOperationAccess().getGtEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:1287:3: (enumLiteral_2= '>=' )
                    {
                    // InternalMyDsl.g:1287:3: (enumLiteral_2= '>=' )
                    // InternalMyDsl.g:1288:4: enumLiteral_2= '>='
                    {
                    enumLiteral_2=(Token)match(input,47,FOLLOW_2); 

                    				current = grammarAccess.getEComparisonOperationAccess().getGteEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getEComparisonOperationAccess().getGteEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalMyDsl.g:1295:3: (enumLiteral_3= '<' )
                    {
                    // InternalMyDsl.g:1295:3: (enumLiteral_3= '<' )
                    // InternalMyDsl.g:1296:4: enumLiteral_3= '<'
                    {
                    enumLiteral_3=(Token)match(input,48,FOLLOW_2); 

                    				current = grammarAccess.getEComparisonOperationAccess().getLtEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getEComparisonOperationAccess().getLtEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalMyDsl.g:1303:3: (enumLiteral_4= '<=' )
                    {
                    // InternalMyDsl.g:1303:3: (enumLiteral_4= '<=' )
                    // InternalMyDsl.g:1304:4: enumLiteral_4= '<='
                    {
                    enumLiteral_4=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getEComparisonOperationAccess().getLteEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getEComparisonOperationAccess().getLteEnumLiteralDeclaration_4());
                    			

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
    // $ANTLR end "ruleEComparisonOperation"


    // $ANTLR start "ruleECurve"
    // InternalMyDsl.g:1314:1: ruleECurve returns [Enumerator current=null] : ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) ) ;
    public final Enumerator ruleECurve() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1320:2: ( ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) ) )
            // InternalMyDsl.g:1321:2: ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) )
            {
            // InternalMyDsl.g:1321:2: ( (enumLiteral_0= 'bn128' ) | (enumLiteral_1= 'bls12_381' ) )
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==50) ) {
                alt15=1;
            }
            else if ( (LA15_0==51) ) {
                alt15=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }
            switch (alt15) {
                case 1 :
                    // InternalMyDsl.g:1322:3: (enumLiteral_0= 'bn128' )
                    {
                    // InternalMyDsl.g:1322:3: (enumLiteral_0= 'bn128' )
                    // InternalMyDsl.g:1323:4: enumLiteral_0= 'bn128'
                    {
                    enumLiteral_0=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getECurveAccess().getBn128EnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getECurveAccess().getBn128EnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1330:3: (enumLiteral_1= 'bls12_381' )
                    {
                    // InternalMyDsl.g:1330:3: (enumLiteral_1= 'bls12_381' )
                    // InternalMyDsl.g:1331:4: enumLiteral_1= 'bls12_381'
                    {
                    enumLiteral_1=(Token)match(input,51,FOLLOW_2); 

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
    // InternalMyDsl.g:1341:1: ruleEHashFunction returns [Enumerator current=null] : ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) ) ;
    public final Enumerator ruleEHashFunction() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;


        	enterRule();

        try {
            // InternalMyDsl.g:1347:2: ( ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) ) )
            // InternalMyDsl.g:1348:2: ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) )
            {
            // InternalMyDsl.g:1348:2: ( (enumLiteral_0= 'Poseidon' ) | (enumLiteral_1= 'MiMC' ) | (enumLiteral_2= 'SHA256' ) )
            int alt16=3;
            switch ( input.LA(1) ) {
            case 52:
                {
                alt16=1;
                }
                break;
            case 53:
                {
                alt16=2;
                }
                break;
            case 54:
                {
                alt16=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }

            switch (alt16) {
                case 1 :
                    // InternalMyDsl.g:1349:3: (enumLiteral_0= 'Poseidon' )
                    {
                    // InternalMyDsl.g:1349:3: (enumLiteral_0= 'Poseidon' )
                    // InternalMyDsl.g:1350:4: enumLiteral_0= 'Poseidon'
                    {
                    enumLiteral_0=(Token)match(input,52,FOLLOW_2); 

                    				current = grammarAccess.getEHashFunctionAccess().getPoseidonEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getEHashFunctionAccess().getPoseidonEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:1357:3: (enumLiteral_1= 'MiMC' )
                    {
                    // InternalMyDsl.g:1357:3: (enumLiteral_1= 'MiMC' )
                    // InternalMyDsl.g:1358:4: enumLiteral_1= 'MiMC'
                    {
                    enumLiteral_1=(Token)match(input,53,FOLLOW_2); 

                    				current = grammarAccess.getEHashFunctionAccess().getMiMCEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getEHashFunctionAccess().getMiMCEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:1365:3: (enumLiteral_2= 'SHA256' )
                    {
                    // InternalMyDsl.g:1365:3: (enumLiteral_2= 'SHA256' )
                    // InternalMyDsl.g:1366:4: enumLiteral_2= 'SHA256'
                    {
                    enumLiteral_2=(Token)match(input,54,FOLLOW_2); 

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
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000060000800L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000180200000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000060006800L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000060004800L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000E00000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x00001FF000000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000101000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000020L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000040000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000009402010L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0003E00000000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000000030L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000800000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000004000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000000010000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000000000040L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x000C000000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0070000000000000L});

}