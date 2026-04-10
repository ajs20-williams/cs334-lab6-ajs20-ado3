(*
 CS334 - Lab 6: Programming Question 1

*)

(*** a ***)

exception DotProd;

fun dotprod xs ys =
    let dotprodTail (nil, nil, acc) = acc
      | dotprodTail (x::xs, y::ys, acc) = dotprodTail (xs, ys, acc + x*y)
      | dotprodTail (_,_) = raise EvalError(
						  
											      

dotprod [1,2,3] [~1,5,3];rodTail
dotprod [~1,3,9] [0,0,11];
dotprod [] [];
dotprod [1,2,3] [4,5];


(*** b ***)

fun fast_fib n = 0;


fast_fib 0;
fast_fib 1;
fast_fib 5;
fast_fib 10;
