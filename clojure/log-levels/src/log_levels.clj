(ns log-levels
  (:require [clojure.string :as str]))

(defn message
  "Takes a string representing a log line
   and returns its message with whitespace trimmed."
  [s]
  (str/trim (second (str/split s #"]: "))))
  

(defn log-level
  "Takes a string representing a log line
   and returns its level in lower-case."
  [s]
  (str/lower-case (subs s 1 (str/index-of s "]"))))
  

(defn reformat
  "Takes a string representing a log line and formats it
   with the message first and the log level in parentheses."
  [s]
  (let [m (str/trim (second (str/split s #"]: ")))
        l (str/lower-case (subs s 1 (str/index-of s "]")))]
    (str m " (" l ")")))
  
