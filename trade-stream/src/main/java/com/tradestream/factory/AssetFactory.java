package com.tradestream.factory;

import com.tradestream.model.asset.Asset;
import com.tradestream.model.asset.Equity;
import com.tradestream.model.asset.FixedDeposit;

public class AssetFactory {

    public static Asset createAsset(String type){
        if("EQUITY".equalsIgnoreCase(type)){
            return new Equity();
        } else if ("FD".equalsIgnoreCase(type)) {
            return new FixedDeposit();
        }
        else{
            throw new IllegalArgumentException("Unknown asset type: "+type);
        }
    }
}
