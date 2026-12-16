import java.io.File;
import java.io.FilenameFilter;
import java.math.BigInteger;
import java.util.ArrayList;

//parent, sheep, scientist, somthing, shadow government
public class Buildings{
    private String buildname = "";
    public BigInteger buildcost = BigInteger.ZERO;
    public BigInteger buildgen = BigInteger.ZERO;
    private int number = 0;
    public Buildings(String name, BigInteger cost, BigInteger gen){
        buildname = name;
        buildcost = cost;
        buildgen = gen;
    }
    
    public void purchase(){
        number++;
        buildcost=buildcost.add(buildcost.divide(BigInteger.TEN));
    }

    public BigInteger getCost(){
        return buildcost;
    }

    public int getNumber(){
        return number;
    }

    public BigInteger getGen(){
        return buildgen;
    }
}