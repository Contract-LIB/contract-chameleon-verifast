
package org.contract_lib.adapters.translation.functions;

import java.util.List;

import org.contract_lib.adapters.translation.TermTranslation;
import org.contract_lib.adapters.translation.TermTranslationProvider;
import org.contract_lib.lang.contract_lib.ast.Sort;
import org.contract_lib.lang.contract_lib.ast.Term;
import org.contract_lib.lang.contract_lib.ast.Symbol;

import org.contract_lib.lang.verifast.ast.VeriFastType;

import com.google.auto.service.AutoService;

import static org.contract_lib.adapters.translation.TermTranslation.UnaryOperatorTranslation;
import static org.contract_lib.adapters.translation.TermTranslation.BinaryOperatorTranslation;
import static org.contract_lib.adapters.translation.TermTranslation.FixpointOperatorTranslation;

@AutoService(TermTranslationProvider.class)
public final record MapTermTranslation() implements TermTranslationProvider {

  public final static Sort.Type CLIB_BOOLEAN = new Sort.Type("Bool");
  public final static VeriFastType VERIFAST_BOOLEAN = new VeriFastType.VeriFastBoolean();

  /*
   * 
   * Verifast specification:
   * java.util.javaspec
   * 
   * fixpoint t2 in_map<t1, t2>(t1 key, list<pair<t1, t2> > map) {
   * switch(map) {
   * case nil: return default_value<t2>;
   * case cons(m, m0): return fst(m) == key ? snd(m) : in_map(key, m0);
   * }
   * }
   * 
   * fixpoint boolean contains_key<t1, t2>(t1 key, list<pair<t1, t2> > map) {
   * switch(map) {
   * case nil: return false;
   * case cons(m, m0): return fst(m) == key ? true : contains_key(key, m0);
   * }
   * }
   * 
   * fixpoint list<pair<t1, t2> > update_value<t1, t2>(t1 key, t2 value,
   * list<pair<t1, t2> > map) {
   * switch(map) {
   * case nil: return nil;
   * case cons(m, m0): return fst(m) == key ? cons(update_snd(value, m), m0) :
   * cons(m, update_value(key, value, m0));
   * }
   * }
   * 
   * fixpoint list<pair<t1, t2> > remove_pair<t1, t2>(t1 key, list<pair<t1, t2> >
   * map) {
   * switch(map) {
   * case nil: return nil;
   * case cons(m, m0): return fst(m) == key ? m0 : cons(m, remove_pair(key, m0));
   * }
   * }
   * 
   * Compare replacements:
   *
   * [ml_regex.org-contract_lib-verified.VerifiedHashMap.init]
   * repl =
   * "//@ ensures result.pred(?result_values) &*& (result_values) == (nil);"
   * 
   * [ml_regex.org-contract_lib-verified.VerifiedHashMap.get]
   * repl = """ //@ requires key.pred() &*& pred(?this_values) &*& true ==
   * contains_key(key, this_value);
   * //@ ensures key.pred() &*& pred(this_values) &*& result.pred() &*& result ==
   * in_map(key, this_value);"""
   * 
   * [ml_regex.org-contract_lib-verified.VerifiedHashMap.contains]
   * repl = """ //@ requires key.pred() &*& pred(?this_values) &*& true;
   * //@ ensures key.pred() &*& pred(this_values) &*& (result) ==
   * contains_key(key, this_value);"""
   * 
   * [ml_regex.org-contract_lib-verified.VerifiedHashMap.put]
   * repl = """ //@ requires key.pred() &*& value.pred() &*&
   * pred(?this_values_old) &*& true;
   * //@ ensures key.pred() &*& value.pred() &*& pred(?this_values) &*&
   * (this_values) == (contains_key_(key, this_values_old) ? update_value(key,
   * value, this_values_old) : cons(pair(key, value), this_values_old);"""
   * 
   */

  public List<TermTranslation> getAll() {
    return List.of();
  }
}
