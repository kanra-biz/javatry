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

// TODO ishido JavaDoc, author追加お願いします by jflute (2026/11/18)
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
    private static final int TOW_DAY_PRICE = 13200;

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
    /**
     * Buy one-day passport, method for park guest.
     * @param handedMoney The money (amount) handed over from park guest. (NotNull, NotMinus)
     * @throws TicketSoldOutException When ticket in booth is sold out.
     * @throws TicketShortMoneyException When the specified money is short for purchase.
     */
    public Ticket buyOneDayPassport(Integer handedMoney) {
        isAffordable(handedMoney, ONE_DAY_PRICE);
        isSoldOut(ONE_DAY_PRICE);
        change = trade(handedMoney, ONE_DAY_PRICE);
        Ticket returnTicket = new Ticket(ONE_DAY_PRICE);
        return returnTicket;
    }

    public TicketBuyResult buyTwoDayPassport(Integer handedMoney) {
        isAffordable(handedMoney, TOW_DAY_PRICE);
        isSoldOut(TOW_DAY_PRICE);
        change = trade(handedMoney, TOW_DAY_PRICE);
        TicketBuyResult returnTicket = new TicketBuyResult(TOW_DAY_PRICE, change);
        return returnTicket;
    }

    private void isAffordable(Integer handedMoney, Integer entranceFee) {
        if (handedMoney < entranceFee) {
            throw new TicketShortMoneyException("Short money: " + handedMoney);
        }
    }
    // memo => voidなのにisから始まる命名で良いのか？

    private void isSoldOut (Integer entranceFee) {
        // 修正時点で入園料金はあるが入園日数はないので、料金からチケットの枚数を判断している
        if (entranceFee == ONE_DAY_PRICE) {
            if (quantity <= 0) {
                throw new TicketSoldOutException("Sold out");
            }
            --quantity;
        } else if (entranceFee == TOW_DAY_PRICE) {
            if (quantity <= 1) {
                throw new TicketSoldOutException("Sold out");
            }
            quantity = quantity - 2;
        }
    }

    private Integer trade (Integer handedMoney, Integer entranceFee) {
        if (salesProceeds != null) {
            salesProceeds = salesProceeds + entranceFee;
        } else {
            salesProceeds = entranceFee;
        }
        change = handedMoney - entranceFee;
        return change;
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
