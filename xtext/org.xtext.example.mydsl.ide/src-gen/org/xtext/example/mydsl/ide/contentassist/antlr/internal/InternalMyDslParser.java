package org.xtext.example.mydsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import org.xtext.example.mydsl.services.MyDslGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalMyDslParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'bn128'", "'bls12_381'", "'Poseidon'", "'MiMC'", "'SHA256'", "'Annotation'", "'{'", "'}'", "'Curve'", "'HashFunction'"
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

    	public void setGrammarAccess(MyDslGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleAnnotation"
    // InternalMyDsl.g:53:1: entryRuleAnnotation : ruleAnnotation EOF ;
    public final void entryRuleAnnotation() throws RecognitionException {
        try {
            // InternalMyDsl.g:54:1: ( ruleAnnotation EOF )
            // InternalMyDsl.g:55:1: ruleAnnotation EOF
            {
             before(grammarAccess.getAnnotationRule()); 
            pushFollow(FOLLOW_1);
            ruleAnnotation();

            state._fsp--;

             after(grammarAccess.getAnnotationRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleAnnotation"


    // $ANTLR start "ruleAnnotation"
    // InternalMyDsl.g:62:1: ruleAnnotation : ( ( rule__Annotation__Group__0 ) ) ;
    public final void ruleAnnotation() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:66:2: ( ( ( rule__Annotation__Group__0 ) ) )
            // InternalMyDsl.g:67:2: ( ( rule__Annotation__Group__0 ) )
            {
            // InternalMyDsl.g:67:2: ( ( rule__Annotation__Group__0 ) )
            // InternalMyDsl.g:68:3: ( rule__Annotation__Group__0 )
            {
             before(grammarAccess.getAnnotationAccess().getGroup()); 
            // InternalMyDsl.g:69:3: ( rule__Annotation__Group__0 )
            // InternalMyDsl.g:69:4: rule__Annotation__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Annotation__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getAnnotationAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleAnnotation"


    // $ANTLR start "ruleECurve"
    // InternalMyDsl.g:78:1: ruleECurve : ( ( rule__ECurve__Alternatives ) ) ;
    public final void ruleECurve() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:82:1: ( ( ( rule__ECurve__Alternatives ) ) )
            // InternalMyDsl.g:83:2: ( ( rule__ECurve__Alternatives ) )
            {
            // InternalMyDsl.g:83:2: ( ( rule__ECurve__Alternatives ) )
            // InternalMyDsl.g:84:3: ( rule__ECurve__Alternatives )
            {
             before(grammarAccess.getECurveAccess().getAlternatives()); 
            // InternalMyDsl.g:85:3: ( rule__ECurve__Alternatives )
            // InternalMyDsl.g:85:4: rule__ECurve__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ECurve__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getECurveAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleECurve"


    // $ANTLR start "ruleEHashFunction"
    // InternalMyDsl.g:94:1: ruleEHashFunction : ( ( rule__EHashFunction__Alternatives ) ) ;
    public final void ruleEHashFunction() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:98:1: ( ( ( rule__EHashFunction__Alternatives ) ) )
            // InternalMyDsl.g:99:2: ( ( rule__EHashFunction__Alternatives ) )
            {
            // InternalMyDsl.g:99:2: ( ( rule__EHashFunction__Alternatives ) )
            // InternalMyDsl.g:100:3: ( rule__EHashFunction__Alternatives )
            {
             before(grammarAccess.getEHashFunctionAccess().getAlternatives()); 
            // InternalMyDsl.g:101:3: ( rule__EHashFunction__Alternatives )
            // InternalMyDsl.g:101:4: rule__EHashFunction__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__EHashFunction__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getEHashFunctionAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleEHashFunction"


    // $ANTLR start "rule__ECurve__Alternatives"
    // InternalMyDsl.g:109:1: rule__ECurve__Alternatives : ( ( ( 'bn128' ) ) | ( ( 'bls12_381' ) ) );
    public final void rule__ECurve__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:113:1: ( ( ( 'bn128' ) ) | ( ( 'bls12_381' ) ) )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==11) ) {
                alt1=1;
            }
            else if ( (LA1_0==12) ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalMyDsl.g:114:2: ( ( 'bn128' ) )
                    {
                    // InternalMyDsl.g:114:2: ( ( 'bn128' ) )
                    // InternalMyDsl.g:115:3: ( 'bn128' )
                    {
                     before(grammarAccess.getECurveAccess().getBn128EnumLiteralDeclaration_0()); 
                    // InternalMyDsl.g:116:3: ( 'bn128' )
                    // InternalMyDsl.g:116:4: 'bn128'
                    {
                    match(input,11,FOLLOW_2); 

                    }

                     after(grammarAccess.getECurveAccess().getBn128EnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:120:2: ( ( 'bls12_381' ) )
                    {
                    // InternalMyDsl.g:120:2: ( ( 'bls12_381' ) )
                    // InternalMyDsl.g:121:3: ( 'bls12_381' )
                    {
                     before(grammarAccess.getECurveAccess().getBls12_381EnumLiteralDeclaration_1()); 
                    // InternalMyDsl.g:122:3: ( 'bls12_381' )
                    // InternalMyDsl.g:122:4: 'bls12_381'
                    {
                    match(input,12,FOLLOW_2); 

                    }

                     after(grammarAccess.getECurveAccess().getBls12_381EnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ECurve__Alternatives"


    // $ANTLR start "rule__EHashFunction__Alternatives"
    // InternalMyDsl.g:130:1: rule__EHashFunction__Alternatives : ( ( ( 'Poseidon' ) ) | ( ( 'MiMC' ) ) | ( ( 'SHA256' ) ) );
    public final void rule__EHashFunction__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:134:1: ( ( ( 'Poseidon' ) ) | ( ( 'MiMC' ) ) | ( ( 'SHA256' ) ) )
            int alt2=3;
            switch ( input.LA(1) ) {
            case 13:
                {
                alt2=1;
                }
                break;
            case 14:
                {
                alt2=2;
                }
                break;
            case 15:
                {
                alt2=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalMyDsl.g:135:2: ( ( 'Poseidon' ) )
                    {
                    // InternalMyDsl.g:135:2: ( ( 'Poseidon' ) )
                    // InternalMyDsl.g:136:3: ( 'Poseidon' )
                    {
                     before(grammarAccess.getEHashFunctionAccess().getPoseidonEnumLiteralDeclaration_0()); 
                    // InternalMyDsl.g:137:3: ( 'Poseidon' )
                    // InternalMyDsl.g:137:4: 'Poseidon'
                    {
                    match(input,13,FOLLOW_2); 

                    }

                     after(grammarAccess.getEHashFunctionAccess().getPoseidonEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalMyDsl.g:141:2: ( ( 'MiMC' ) )
                    {
                    // InternalMyDsl.g:141:2: ( ( 'MiMC' ) )
                    // InternalMyDsl.g:142:3: ( 'MiMC' )
                    {
                     before(grammarAccess.getEHashFunctionAccess().getMiMCEnumLiteralDeclaration_1()); 
                    // InternalMyDsl.g:143:3: ( 'MiMC' )
                    // InternalMyDsl.g:143:4: 'MiMC'
                    {
                    match(input,14,FOLLOW_2); 

                    }

                     after(grammarAccess.getEHashFunctionAccess().getMiMCEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalMyDsl.g:147:2: ( ( 'SHA256' ) )
                    {
                    // InternalMyDsl.g:147:2: ( ( 'SHA256' ) )
                    // InternalMyDsl.g:148:3: ( 'SHA256' )
                    {
                     before(grammarAccess.getEHashFunctionAccess().getSHA256EnumLiteralDeclaration_2()); 
                    // InternalMyDsl.g:149:3: ( 'SHA256' )
                    // InternalMyDsl.g:149:4: 'SHA256'
                    {
                    match(input,15,FOLLOW_2); 

                    }

                     after(grammarAccess.getEHashFunctionAccess().getSHA256EnumLiteralDeclaration_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__EHashFunction__Alternatives"


    // $ANTLR start "rule__Annotation__Group__0"
    // InternalMyDsl.g:157:1: rule__Annotation__Group__0 : rule__Annotation__Group__0__Impl rule__Annotation__Group__1 ;
    public final void rule__Annotation__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:161:1: ( rule__Annotation__Group__0__Impl rule__Annotation__Group__1 )
            // InternalMyDsl.g:162:2: rule__Annotation__Group__0__Impl rule__Annotation__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Annotation__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__0"


    // $ANTLR start "rule__Annotation__Group__0__Impl"
    // InternalMyDsl.g:169:1: rule__Annotation__Group__0__Impl : ( () ) ;
    public final void rule__Annotation__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:173:1: ( ( () ) )
            // InternalMyDsl.g:174:1: ( () )
            {
            // InternalMyDsl.g:174:1: ( () )
            // InternalMyDsl.g:175:2: ()
            {
             before(grammarAccess.getAnnotationAccess().getAnnotationAction_0()); 
            // InternalMyDsl.g:176:2: ()
            // InternalMyDsl.g:176:3: 
            {
            }

             after(grammarAccess.getAnnotationAccess().getAnnotationAction_0()); 

            }


            }

        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__0__Impl"


    // $ANTLR start "rule__Annotation__Group__1"
    // InternalMyDsl.g:184:1: rule__Annotation__Group__1 : rule__Annotation__Group__1__Impl rule__Annotation__Group__2 ;
    public final void rule__Annotation__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:188:1: ( rule__Annotation__Group__1__Impl rule__Annotation__Group__2 )
            // InternalMyDsl.g:189:2: rule__Annotation__Group__1__Impl rule__Annotation__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Annotation__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__1"


    // $ANTLR start "rule__Annotation__Group__1__Impl"
    // InternalMyDsl.g:196:1: rule__Annotation__Group__1__Impl : ( 'Annotation' ) ;
    public final void rule__Annotation__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:200:1: ( ( 'Annotation' ) )
            // InternalMyDsl.g:201:1: ( 'Annotation' )
            {
            // InternalMyDsl.g:201:1: ( 'Annotation' )
            // InternalMyDsl.g:202:2: 'Annotation'
            {
             before(grammarAccess.getAnnotationAccess().getAnnotationKeyword_1()); 
            match(input,16,FOLLOW_2); 
             after(grammarAccess.getAnnotationAccess().getAnnotationKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__1__Impl"


    // $ANTLR start "rule__Annotation__Group__2"
    // InternalMyDsl.g:211:1: rule__Annotation__Group__2 : rule__Annotation__Group__2__Impl rule__Annotation__Group__3 ;
    public final void rule__Annotation__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:215:1: ( rule__Annotation__Group__2__Impl rule__Annotation__Group__3 )
            // InternalMyDsl.g:216:2: rule__Annotation__Group__2__Impl rule__Annotation__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Annotation__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__2"


    // $ANTLR start "rule__Annotation__Group__2__Impl"
    // InternalMyDsl.g:223:1: rule__Annotation__Group__2__Impl : ( '{' ) ;
    public final void rule__Annotation__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:227:1: ( ( '{' ) )
            // InternalMyDsl.g:228:1: ( '{' )
            {
            // InternalMyDsl.g:228:1: ( '{' )
            // InternalMyDsl.g:229:2: '{'
            {
             before(grammarAccess.getAnnotationAccess().getLeftCurlyBracketKeyword_2()); 
            match(input,17,FOLLOW_2); 
             after(grammarAccess.getAnnotationAccess().getLeftCurlyBracketKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__2__Impl"


    // $ANTLR start "rule__Annotation__Group__3"
    // InternalMyDsl.g:238:1: rule__Annotation__Group__3 : rule__Annotation__Group__3__Impl rule__Annotation__Group__4 ;
    public final void rule__Annotation__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:242:1: ( rule__Annotation__Group__3__Impl rule__Annotation__Group__4 )
            // InternalMyDsl.g:243:2: rule__Annotation__Group__3__Impl rule__Annotation__Group__4
            {
            pushFollow(FOLLOW_5);
            rule__Annotation__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__3"


    // $ANTLR start "rule__Annotation__Group__3__Impl"
    // InternalMyDsl.g:250:1: rule__Annotation__Group__3__Impl : ( ( rule__Annotation__Group_3__0 )? ) ;
    public final void rule__Annotation__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:254:1: ( ( ( rule__Annotation__Group_3__0 )? ) )
            // InternalMyDsl.g:255:1: ( ( rule__Annotation__Group_3__0 )? )
            {
            // InternalMyDsl.g:255:1: ( ( rule__Annotation__Group_3__0 )? )
            // InternalMyDsl.g:256:2: ( rule__Annotation__Group_3__0 )?
            {
             before(grammarAccess.getAnnotationAccess().getGroup_3()); 
            // InternalMyDsl.g:257:2: ( rule__Annotation__Group_3__0 )?
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==19) ) {
                alt3=1;
            }
            switch (alt3) {
                case 1 :
                    // InternalMyDsl.g:257:3: rule__Annotation__Group_3__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Annotation__Group_3__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAnnotationAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__3__Impl"


    // $ANTLR start "rule__Annotation__Group__4"
    // InternalMyDsl.g:265:1: rule__Annotation__Group__4 : rule__Annotation__Group__4__Impl rule__Annotation__Group__5 ;
    public final void rule__Annotation__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:269:1: ( rule__Annotation__Group__4__Impl rule__Annotation__Group__5 )
            // InternalMyDsl.g:270:2: rule__Annotation__Group__4__Impl rule__Annotation__Group__5
            {
            pushFollow(FOLLOW_5);
            rule__Annotation__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__4"


    // $ANTLR start "rule__Annotation__Group__4__Impl"
    // InternalMyDsl.g:277:1: rule__Annotation__Group__4__Impl : ( ( rule__Annotation__Group_4__0 )? ) ;
    public final void rule__Annotation__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:281:1: ( ( ( rule__Annotation__Group_4__0 )? ) )
            // InternalMyDsl.g:282:1: ( ( rule__Annotation__Group_4__0 )? )
            {
            // InternalMyDsl.g:282:1: ( ( rule__Annotation__Group_4__0 )? )
            // InternalMyDsl.g:283:2: ( rule__Annotation__Group_4__0 )?
            {
             before(grammarAccess.getAnnotationAccess().getGroup_4()); 
            // InternalMyDsl.g:284:2: ( rule__Annotation__Group_4__0 )?
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==20) ) {
                alt4=1;
            }
            switch (alt4) {
                case 1 :
                    // InternalMyDsl.g:284:3: rule__Annotation__Group_4__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__Annotation__Group_4__0();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getAnnotationAccess().getGroup_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__4__Impl"


    // $ANTLR start "rule__Annotation__Group__5"
    // InternalMyDsl.g:292:1: rule__Annotation__Group__5 : rule__Annotation__Group__5__Impl ;
    public final void rule__Annotation__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:296:1: ( rule__Annotation__Group__5__Impl )
            // InternalMyDsl.g:297:2: rule__Annotation__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Annotation__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__5"


    // $ANTLR start "rule__Annotation__Group__5__Impl"
    // InternalMyDsl.g:303:1: rule__Annotation__Group__5__Impl : ( '}' ) ;
    public final void rule__Annotation__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:307:1: ( ( '}' ) )
            // InternalMyDsl.g:308:1: ( '}' )
            {
            // InternalMyDsl.g:308:1: ( '}' )
            // InternalMyDsl.g:309:2: '}'
            {
             before(grammarAccess.getAnnotationAccess().getRightCurlyBracketKeyword_5()); 
            match(input,18,FOLLOW_2); 
             after(grammarAccess.getAnnotationAccess().getRightCurlyBracketKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group__5__Impl"


    // $ANTLR start "rule__Annotation__Group_3__0"
    // InternalMyDsl.g:319:1: rule__Annotation__Group_3__0 : rule__Annotation__Group_3__0__Impl rule__Annotation__Group_3__1 ;
    public final void rule__Annotation__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:323:1: ( rule__Annotation__Group_3__0__Impl rule__Annotation__Group_3__1 )
            // InternalMyDsl.g:324:2: rule__Annotation__Group_3__0__Impl rule__Annotation__Group_3__1
            {
            pushFollow(FOLLOW_6);
            rule__Annotation__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_3__0"


    // $ANTLR start "rule__Annotation__Group_3__0__Impl"
    // InternalMyDsl.g:331:1: rule__Annotation__Group_3__0__Impl : ( 'Curve' ) ;
    public final void rule__Annotation__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:335:1: ( ( 'Curve' ) )
            // InternalMyDsl.g:336:1: ( 'Curve' )
            {
            // InternalMyDsl.g:336:1: ( 'Curve' )
            // InternalMyDsl.g:337:2: 'Curve'
            {
             before(grammarAccess.getAnnotationAccess().getCurveKeyword_3_0()); 
            match(input,19,FOLLOW_2); 
             after(grammarAccess.getAnnotationAccess().getCurveKeyword_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_3__0__Impl"


    // $ANTLR start "rule__Annotation__Group_3__1"
    // InternalMyDsl.g:346:1: rule__Annotation__Group_3__1 : rule__Annotation__Group_3__1__Impl ;
    public final void rule__Annotation__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:350:1: ( rule__Annotation__Group_3__1__Impl )
            // InternalMyDsl.g:351:2: rule__Annotation__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Annotation__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_3__1"


    // $ANTLR start "rule__Annotation__Group_3__1__Impl"
    // InternalMyDsl.g:357:1: rule__Annotation__Group_3__1__Impl : ( ( rule__Annotation__CurveAssignment_3_1 ) ) ;
    public final void rule__Annotation__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:361:1: ( ( ( rule__Annotation__CurveAssignment_3_1 ) ) )
            // InternalMyDsl.g:362:1: ( ( rule__Annotation__CurveAssignment_3_1 ) )
            {
            // InternalMyDsl.g:362:1: ( ( rule__Annotation__CurveAssignment_3_1 ) )
            // InternalMyDsl.g:363:2: ( rule__Annotation__CurveAssignment_3_1 )
            {
             before(grammarAccess.getAnnotationAccess().getCurveAssignment_3_1()); 
            // InternalMyDsl.g:364:2: ( rule__Annotation__CurveAssignment_3_1 )
            // InternalMyDsl.g:364:3: rule__Annotation__CurveAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__Annotation__CurveAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getAnnotationAccess().getCurveAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_3__1__Impl"


    // $ANTLR start "rule__Annotation__Group_4__0"
    // InternalMyDsl.g:373:1: rule__Annotation__Group_4__0 : rule__Annotation__Group_4__0__Impl rule__Annotation__Group_4__1 ;
    public final void rule__Annotation__Group_4__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:377:1: ( rule__Annotation__Group_4__0__Impl rule__Annotation__Group_4__1 )
            // InternalMyDsl.g:378:2: rule__Annotation__Group_4__0__Impl rule__Annotation__Group_4__1
            {
            pushFollow(FOLLOW_7);
            rule__Annotation__Group_4__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Annotation__Group_4__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_4__0"


    // $ANTLR start "rule__Annotation__Group_4__0__Impl"
    // InternalMyDsl.g:385:1: rule__Annotation__Group_4__0__Impl : ( 'HashFunction' ) ;
    public final void rule__Annotation__Group_4__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:389:1: ( ( 'HashFunction' ) )
            // InternalMyDsl.g:390:1: ( 'HashFunction' )
            {
            // InternalMyDsl.g:390:1: ( 'HashFunction' )
            // InternalMyDsl.g:391:2: 'HashFunction'
            {
             before(grammarAccess.getAnnotationAccess().getHashFunctionKeyword_4_0()); 
            match(input,20,FOLLOW_2); 
             after(grammarAccess.getAnnotationAccess().getHashFunctionKeyword_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_4__0__Impl"


    // $ANTLR start "rule__Annotation__Group_4__1"
    // InternalMyDsl.g:400:1: rule__Annotation__Group_4__1 : rule__Annotation__Group_4__1__Impl ;
    public final void rule__Annotation__Group_4__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:404:1: ( rule__Annotation__Group_4__1__Impl )
            // InternalMyDsl.g:405:2: rule__Annotation__Group_4__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Annotation__Group_4__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_4__1"


    // $ANTLR start "rule__Annotation__Group_4__1__Impl"
    // InternalMyDsl.g:411:1: rule__Annotation__Group_4__1__Impl : ( ( rule__Annotation__HashFunctionAssignment_4_1 ) ) ;
    public final void rule__Annotation__Group_4__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:415:1: ( ( ( rule__Annotation__HashFunctionAssignment_4_1 ) ) )
            // InternalMyDsl.g:416:1: ( ( rule__Annotation__HashFunctionAssignment_4_1 ) )
            {
            // InternalMyDsl.g:416:1: ( ( rule__Annotation__HashFunctionAssignment_4_1 ) )
            // InternalMyDsl.g:417:2: ( rule__Annotation__HashFunctionAssignment_4_1 )
            {
             before(grammarAccess.getAnnotationAccess().getHashFunctionAssignment_4_1()); 
            // InternalMyDsl.g:418:2: ( rule__Annotation__HashFunctionAssignment_4_1 )
            // InternalMyDsl.g:418:3: rule__Annotation__HashFunctionAssignment_4_1
            {
            pushFollow(FOLLOW_2);
            rule__Annotation__HashFunctionAssignment_4_1();

            state._fsp--;


            }

             after(grammarAccess.getAnnotationAccess().getHashFunctionAssignment_4_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__Group_4__1__Impl"


    // $ANTLR start "rule__Annotation__CurveAssignment_3_1"
    // InternalMyDsl.g:427:1: rule__Annotation__CurveAssignment_3_1 : ( ruleECurve ) ;
    public final void rule__Annotation__CurveAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:431:1: ( ( ruleECurve ) )
            // InternalMyDsl.g:432:2: ( ruleECurve )
            {
            // InternalMyDsl.g:432:2: ( ruleECurve )
            // InternalMyDsl.g:433:3: ruleECurve
            {
             before(grammarAccess.getAnnotationAccess().getCurveECurveEnumRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleECurve();

            state._fsp--;

             after(grammarAccess.getAnnotationAccess().getCurveECurveEnumRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__CurveAssignment_3_1"


    // $ANTLR start "rule__Annotation__HashFunctionAssignment_4_1"
    // InternalMyDsl.g:442:1: rule__Annotation__HashFunctionAssignment_4_1 : ( ruleEHashFunction ) ;
    public final void rule__Annotation__HashFunctionAssignment_4_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalMyDsl.g:446:1: ( ( ruleEHashFunction ) )
            // InternalMyDsl.g:447:2: ( ruleEHashFunction )
            {
            // InternalMyDsl.g:447:2: ( ruleEHashFunction )
            // InternalMyDsl.g:448:3: ruleEHashFunction
            {
             before(grammarAccess.getAnnotationAccess().getHashFunctionEHashFunctionEnumRuleCall_4_1_0()); 
            pushFollow(FOLLOW_2);
            ruleEHashFunction();

            state._fsp--;

             after(grammarAccess.getAnnotationAccess().getHashFunctionEHashFunctionEnumRuleCall_4_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Annotation__HashFunctionAssignment_4_1"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000010000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000020000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x00000000001C0000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000001800L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x000000000000E000L});

}