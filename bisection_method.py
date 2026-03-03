import math

# Define the function here
def f(x):
    # Example: f(x) = x^3 - x - 2
    return x**5 - 4*(x**2) + 5


def bisection_method(a, b, error_limit):
    if f(a) * f(b) >= 0:
        print("Bisection method fails. f(a) and f(b) must have opposite signs.")
        return

    print("Iter\t a\t\t b\t\t Xr\t\t f(Xr)\t\t Error(%)")
    print("-------------------------------------------------------------------")

    xr_old = None
    iteration = 1

    while True:
        xr = (a + b) / 2
        fxr = f(xr)

        if xr_old is not None:
            error = abs((xr - xr_old) / xr) * 100
        else:
            error = 100  # First iteration

        print(f"{iteration}\t {a:.6f}\t {b:.6f}\t {xr:.6f}\t {fxr:.6f}\t {error:.6f}")

        if error < error_limit:
            break

        if f(a) * fxr < 0:
            b = xr
        else:
            a = xr

        xr_old = xr
        iteration += 1

    print("\nApproximate root:", xr)
    print("Error reached:", error, "%")


# --------- USER INPUT ---------
a = float(input("Enter lower bound a: "))
b = float(input("Enter upper bound b: "))
error_limit = 0.0001#float(input("Enter allowed percentage error: "))

bisection_method(a, b, error_limit)
