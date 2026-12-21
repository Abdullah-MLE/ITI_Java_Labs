@FunctionalInterface
public interface TempConvert<T,R>{
    void calculate(T Temp, R res);
}
