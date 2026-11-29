package app;
/*
 * Decompiled with CFR 0.152.
 */
final class bv
implements be {
    private final aR b;
    bv(aJ aJ2, aR aR2) {
        this.b = aR2;
    }

    static {
    }

    @Override
    public final void aT() {
        for (int i2 = 0; i2 < this.b.k.length; ++i2) {
            df df2;
            String string = "";
            if (this.b.k[i2] < 100) {
                df2 = aJ.df_c(this.b.k[i2]);
                if (this.b.k[i2] < 50) {
                    string = aG.ez_a((int)this.b.k[i2]).var_java_lang_String_a;
                } else if (aG.d_a((int)this.b.k[i2]).h == 1) {
                    string = et.cm + " " + aG.d_a((int)this.b.k[i2]).var_java_lang_String_a;
                } else if (aG.d_a((int)this.b.k[i2]).h == 2) {
                    string = et.cl + " " + aG.d_a((int)this.b.k[i2]).var_java_lang_String_a;
                }
            } else {
                df2 = aJ.b(this.b.k[i2]);
                string = aJ.aH_a((int)this.b.k[i2]).b;
            }
            if (df2 != null && df2.l >= this.b.l[i2]) continue;
            fd.w(et.eU + string);
            return;
        }
        aK.a().h(this.b.V);
        eb.a().i();
    }

}

