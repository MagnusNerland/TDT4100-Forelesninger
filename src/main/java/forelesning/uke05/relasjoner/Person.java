package uke5.relasjoner;

public class Partner<T> implements Parternable<T> {
    private Parternable<T> partner;

    public T getPartner() {
        return partner;
    }

    public void setPartner(T partner) {
        if (this == partner) {
            throw new IllegalArgumentException("A person cannot be their own spouse.");
        }

        // Do nothing if already partners. This is to avoid infinite loops.
    
        if (this.partner == partner)
            return;

        // To avoid infinite loops, we set this.partner before calling setPartner on the existing partner.
        // We need to store the original this.partner
        T former_partner = this.partner;
        this.partner = partner;

        //  If we were partners with someone before, we must divorce them
        if (former_partner != null) {
            former_partner.setPartner(null);
        }
        
        // If we partner with someone, they must also partner with us
        if (partner != null) {
            partner.setPartner(this);
        }
    }
}
