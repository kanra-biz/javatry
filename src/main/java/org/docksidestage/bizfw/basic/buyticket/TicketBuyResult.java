package org.docksidestage.bizfw.basic.buyticket;

// TODO ishido javadoc直下の空行削除。他のクラスと細かい体裁も統一しましょう by jflute (2026/12/04)
// →完了
/**
 * @author kanra-biz
 */
public class TicketBuyResult {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private final int displayPrice; // written on ticket, park guest can watch this
    private final int change;
    private final int entryDays;

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public TicketBuyResult(int displayPrice, int change, int entryDays) {
        this.displayPrice = displayPrice;
        this.change = change;
        this.entryDays = entryDays;
    }

    // ===================================================================================
    //                                                                       processTicket
    //                                                                       =============
    // TODO jflute 次回深堀りで (2026/12/04)
    public Ticket getTicket() {
        Ticket returnTicket = new Ticket(displayPrice, entryDays);
        return returnTicket;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getDisplayPrice() {
        return displayPrice;
    }

    // TODO ishido 括弧の改行、降りてたり降りてなかったり、統一感は出したい by jflute (2026/12/04)
    // →完了
    public int getChange() {
        return change;
    }
}
