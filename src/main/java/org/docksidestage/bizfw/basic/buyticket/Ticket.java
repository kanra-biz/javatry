/*
 * Copyright 2019-2025 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language
 * governing permissions and limitations under the License.
 */
package org.docksidestage.bizfw.basic.buyticket;

// #1on1: $javadoc, いつどういうときに付けるの？ (2026/12/17)
// $伝えたいことがあるときに書くといっても曖昧。基準もわからない。
// o チームに依る、チームポリシーがあればそのとおりに
//
// e.g. from DBFlute Intro
// /** テーブル名やカラム名が大文字ベースかどうか？ (大文字に変換するかどうか？) */
// @Required
// public Boolean upperCaseBasic;
//
// /** DBコメントの中の別名を区切るデリミタ (DBコメントに別名を入れてない場合は必ずnull) */
// public String aliasDelimiterInDbComment;
//
// o 変数名でわかる情報の曖昧さを日本語で補完する (読むスピードを早める)
// o 変数名で読み取れない情報を補完する (どうしても変数名には入らない情報)
//  i e.g. 大文字に変換するかどうか？ どういうときにnullになるか？
//
// NxBatchRecorder の例も見てみた。
//
// AIもコメントを読む。適切なコメントがあると、AIの成果にも影響してくるという体感。
// (コメントは、プロンプトを補完する業務情報とも言えるかも!?)
//
// コメントの書く作業自体はAIがだいぶやってくれるので...
// 人間はコメントに対する期待値を知っていることが大事。
// ただ、

// $自分が書き始めて急に増え始めたらシステムのバランスは？
// そこは関係ないで良いと思う。コメント有無のバランスが整ってなくても害はない。
//
// 現場のDB区分値のcommentのノイズ話。
//
// ITにおける日本語ってのは、人間(AIも含む)が見るものなので、
// 何を書けばいいのか？ってのは、ルールで決まるものじゃなく、
// 「誰がどの状況で見るのか？」で決まる。それを知らなければ書きようがない。
// (コードはコンパイラーが読むもの、コメントは人間が読むもの)
//
// TODO ishido [読み物課題]オートマティックおうむ返しコメントより背景や理由を by jflute (2026/12/17)
// https://jflute.hatenadiary.jp/entry/20180625/repeatablecomment
/**
 * @author jflute
 * @author kanra-biz
 */
public class Ticket {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    // TODO ishido $alreadyInDaysだー by jflute (2026/12/17)
    // 自分で気づいたの素晴らしい。
    private final int displayPrice; // written on ticket, park guest can watch this
    
    // #1on1: もし alreadyInDay に日本語の概要(タイトル)を付けるとしたら？ (2026/12/17)
    // TODO ishido alreadyInDayの日本語の概要(タイトル)を書いてみましょう by jflute (2026/12/17)
    /** xxxxxxxx */
    private int alreadyInDay; // true means this ticket is unavailable

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public Ticket(int displayPrice, int entryDays) {
        this.displayPrice = displayPrice;
        alreadyInDay = entryDays;
    }

    // ===================================================================================
    //                                                                             In Park
    //                                                                             =======
    public void doInPark() {
        if (alreadyInDay == 0) {
            throw new IllegalStateException("Already in park by this ticket: displayedPrice=" + displayPrice);
        }
        alreadyInDay--;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getDisplayPrice() {
        return displayPrice;
    }

    public int isAlreadyIn() {
        return alreadyInDay;
    }
}
