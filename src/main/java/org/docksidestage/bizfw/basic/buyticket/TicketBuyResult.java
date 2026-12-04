package org.docksidestage.bizfw.basic.buyticket;

/**
 * @author kanra-biz
 */

public class TicketBuyResult {

    // ===================================================================================
    //                                                                           Attribute
    //                                                                           =========
    private final int displayPrice; // written on ticket, park guest can watch this
    private final int change;

    // ===================================================================================
    //                                                                         Constructor
    //                                                                         ===========
    public TicketBuyResult(int displayPrice, int change) {
        this.displayPrice = displayPrice;
        this.change = change;
    }

    // ===================================================================================
    //                                                                       processTicket
    //                                                                       =============
    public Ticket getTicket() {
        Ticket returnTicket = new Ticket(displayPrice);
        return returnTicket;
    }

    // ===================================================================================
    //                                                                            Accessor
    //                                                                            ========
    public int getDisplayPrice() {
        return displayPrice;
    }

    public int getChange(){ return change; }
}
