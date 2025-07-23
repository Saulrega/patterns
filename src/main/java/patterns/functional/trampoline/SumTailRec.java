package patterns.functional.trampoline;

public class SumTailRec {
    public static Trampoline<Long> sum(long acc, long n) {
        if (n == 0) {
            return Trampoline.done(acc);
        } else {
            return Trampoline.more(() -> sum(acc + n, n - 1));
        }
    }
}
