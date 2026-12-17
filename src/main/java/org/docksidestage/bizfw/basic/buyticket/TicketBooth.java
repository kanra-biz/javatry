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

// #1on1: $全体像を把握するコツは？ (2026/12/04)
// プロジェクト構成からpackage構成までトップダウン
// $自分でボトムアップでやってしまっていた
// トップとボトムの両軸でやってみましょう。
//
// 一方で、コード読む地力も必要なので、積み重ね、ただ時間が掛かるので

// TODO ishido JavaDoc, author追加お願いします by jflute (2026/11/18)
// →前回完了
/**
 * @author jflute
 * @author kanra-biz
 */
public class TicketBooth {

    // ===================================================================================
    //                                                                          Definition
    //                                                                          ==========
    private static final int MAX_QUANTITY = 10;
    private static final int ONE_DAY_PRICE = 7400; // when 2019/06/15
    // TODO ishido とう (TWO) になっている by jflute (2026/12/04)
    // →完了
    private static final int TWO_DAY_PRICE = 13200;

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private int quantity = MAX_QUANTITY;
    private Integer salesProceeds; // null allowed: until first purchase
    private Integer change;

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public TicketBooth() {
    }

    // ===================================================================================
    //                                                                          Buy Ticket
    //                                                                          ==========
    // you can rewrite comments for your own language by jflute
    // e.g. Japanese
    // /**
    // * 1Dayパスポートを買う、パークゲスト用のメソッド。
    // * @param handedMoney パークゲストから手渡しされたお金(金額) (NotNull, NotMinus)
    // * @throws TicketSoldOutException ブース内のチケットが売り切れだったら
    // * @throws TicketShortMoneyException 買うのに金額が足りなかったら
    // */
    // TODO ishido javadoc, 戻り値を追加しているので、@returnを追加しましょう by jflute (2026/12/04)
    // (日本語でOKです)
    // →完了
    /**
     * Buy one-day passport, method for park guest.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     * @return 購入するOneDayチケットを返す
     */
    public Ticket buyOneDayPassport(Integer handedMoney) {
        // done ishido ONE_DAY...部分が多いとコピペ時にミス起こりやすいので、せめて変数抽出してしましょう by jflute (2026/12/04)
        // →完了
        // #1on1: $oneDayとtwoDayで構造がほぼ同じなのでさらに再利用してもいいのかも!? (2026/12/17)
        // 良いと思います。流れは同じだし、逆に言うと、流れはコピペされちゃってるとも言える。
        // assertAffordable()みたいな詳細ロジック(部品)は再利用できてるけど...
        // それをどう呼ぶか？っていうコントロールロジック(流れ/組み立て)は実は冗長と言える。
        // $DDDで同じようなドメインをまとめるのが好き、そこに通じるところがある。
        // 基本は、「業務概念を見出して、概念が同じであれば再利用する」
        // コードが同じだから再利用するのではなく、概念(意味)が同じだから再利用する。
        // コードが同じがきっかけでも、概念が同じかどうか考えて、再利用判断する。
        int price = ONE_DAY_PRICE;
        int entryDays = 1;
        assertAffordable(handedMoney, price);
        assertBuyable(entryDays);
        trade(handedMoney, price);
        Ticket returnTicket = new Ticket(price, entryDays);
        return returnTicket;
    }

    public TicketBuyResult buyTwoDayPassport(Integer handedMoney) {
        int price = TWO_DAY_PRICE;
        int entryDays = 2;
        assertAffordable(handedMoney, price);
        assertBuyable(entryDays);
        trade(handedMoney, price);
        TicketBuyResult returnTicket = new TicketBuyResult(price, change, entryDays);
        return returnTicket;
    }

    private void assertAffordable(Integer handedMoney, Integer entranceFee) {
        if (handedMoney < entranceFee) {
            throw new TicketShortMoneyException("Short money: " + handedMoney);
        }
    }
    // memo => voidなのにisから始まる命名で良いのか？
    // done ishido isというメソッド名をどうにか by jflute (2026/12/04)
    // →完了
    // $isはだいたいbooleanを戻すときのイメージ、元々boolean戻しのイメージだったけど...
    // で確かに、"命名で良いのか？" の通り、多くの人がbooleanを戻してるだろうとほぼ思ってしまう。
    // なので、throwしてる感(エラーで落としてる感)のあるメソッド名にしたいところ。
    // (判定だけじゃなく後処理もしてるイメージ)
    // $validate, でもちょっと意味広いかも？
    // validate全然悪くない。あえて少し気にするとしたら、validateが入力チェック感が強い。
    // Affordableは全然良い、SoldOutが少しためらうくらい。でも80,90点くらい行ってる感じ。
    // validateにしたとして...
    // o validateAffordable() // 買えるかどうかをvalidateする → Affordableじゃなければ例外
    // o validateSoldOut()    // 売り切れかどうかをvalidateする → SoldOutだったら例外
    // validateの後ろは正しいのが来るのか？間違いが来るのか？
    // $学生時代はバラバラだったかも
    // jfluteの知ってる範囲では決まりがない印象。(仮にあったとしても世に浸透してるか!?)
    // (↑実際どうだろう？)
    // validateの後はチェックする対象物が来るだけで結果を目的語にするイメージが少ない。
    // よくあるイメージは validateHandedMoney() というような感じ。
    // あとはSoldOutの方は validateQuantity() も悪くない。
    // 少し意味をぼかしているのが、なんのチェックしてるのかがメソッドには現れない。
    // 広い意味になるので、直感的ではない一方で、他のチェックも入れることができる。
    // validateHandedMoney() の中に assertAffordable() があってもいい。
    //
    // validateSoldOut() → 文脈でわかるけど、文脈に頼らなくてもわかるようにしたいところ
    // checkSoldOut()も同じ話。ちょっと曖昧になりがちな言葉たち。
    // 
    // assertAffordable() → これは正しい方が目的語に来るブランドが高い。
    // かつ、Affordableじゃなかったら例外が投げられる感が強い。
    //
    // validateは例外投げるイメージ強い。
    // checkはどっちもありえる。boolean戻しも例外も、その他もありえる印象。
    //
    // まとめると...
    //
    // 良し悪しの明確さ: assert
    // やることの明確さ: assert, (validate)
    // 例外throw感: assert, validate, (check)
    //
    // 逆に言うと、assertは曖昧にしづらい言葉。
    // 広いvalidateメソッドの中で、assertメソッドを呼ぶとか全然アリ。
    //
    // 言葉によって抽象度が変わる。
    // ぼくらは普段から抽象度をコントロールして会話している。
    // $イメージある
    // 抽象度にいっぱい頼ってる。抽象度には意図が入ったりもする。

    // done ishido メソッド名の後ろ、空白が空いている by jflute (2026/12/04)
    // →完了
    private void assertBuyable(Integer entryDays) {
        // 修正時点で入園料金はあるが入園日数はないので、料金からチケットの枚数を判断している
        // done ishido ↑の思いを実現してみてください。 by jflute (2026/12/04)
        // →完了
        if (quantity < entryDays) {
            throw new TicketSoldOutException("Sold out");
        }
        quantity = quantity - entryDays;
    }

    private void trade(Integer handedMoney, Integer entranceFee) {
        if (salesProceeds != null) {
            salesProceeds = salesProceeds + entranceFee;
        } else {
            salesProceeds = entranceFee;
        }
        // done ishido インスタンス変数に格納する箇所が二箇所あるので、どちらかに統一 by jflute (2026/12/04)
        // →完了
        // $private内に留めるがいいかな、quantityとかはそうしている
        // $でもControllerやModelの感覚で言うとデータはいじらない方が...
        // まず、統一感ってとことの感覚はとても素晴らしい。自分もそう思う。
        // レイヤードアーキテクチャの世界の話と、純粋Javaだけのオブジェクト指向の話と、
        // ちょっと変わるところはあるので、ここだとメソッドは...
        // というかオブジェクト指向によるメソッドは「データを取り扱うところ」なので、
        // 堂々とインスタンス変数はいじってOKです。参照もOKだし更新もOK。
        //
        // ということで、統一感をとにかく取ってくれればというところ。
        change = handedMoney - entranceFee;
    }

    public static class TicketSoldOutException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketSoldOutException(String msg) {
            super(msg);
        }
    }

    public static class TicketShortMoneyException extends RuntimeException {

        private static final long serialVersionUID = 1L;

        public TicketShortMoneyException(String msg) {
            super(msg);
        }
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getQuantity() {
        return quantity;
    }

    public Integer getSalesProceeds() {
        return salesProceeds;
    }
}
