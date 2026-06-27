<div style="background-color: #1e1e2e; padding: 25px; border-radius: 12px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Helvetica, Arial, sans-serif; color: #cdd6f4; box-shadow: 0 4px 20px rgba(0,0,0,0.3); border: 1px solid #313244;">

<h1 style="color: #cba6f7; border-bottom: 2px solid #cba6f7; padding-bottom: 10px; margin-top: 0; display: flex; align-items: center; gap: 10px; font-size: 28px;">
  <span>🎵</span> CoreAudio - Java Console Music Player
</h1>

<div style="display: flex; gap: 8px; margin-bottom: 20px;">
  <img src="https://img.shields.io/badge/Java-11%2B-orange?logo=java&style=flat-square" alt="Java Version">
  <img src="https://img.shields.io/badge/License-MIT-blue.svg?style=flat-square" alt="License">
  <img src="https://img.shields.io/badge/Build-Native_Java-success?style=flat-square" alt="Build">
</div>

<p style="line-height: 1.6; font-size: 15px; color: #a6adc8; margin-bottom: 25px;">
  A modern, lightweight console-based digital music player written entirely in Java, CoreAudio parses working project environments for <code>.wav</code> spatial digital audio formats, automatically instantiates an active linear playlist queue, and handles standard playback events utilizing native standard development kit (SDK) audio sub-systems. The system maps internal states across individual user input loops, decoupling environment tracking systems from the core audio thread worker through the structural layout detailed below:
</p>

```text
MusicPlayer (Console App)
 │
 ├── ⚙️ State Variables (Static fields tracking audio state)
 │    ├── clip (javax.sound.sampled.Clip)
 │    ├── audioStream (AudioInputStream)
 │    ├── playlist (List<File> filled with .wav files)
 │    ├── currentSongIndex (int pointers)
 │    ├── isPaused (boolean)
 │    └── clipTimePosition (long tracks microsecond mark)
 │
 ├── 🚀 Initialization & Main Loop
 │    ├── Directory scanner (loads local *.wav files)
 │    └── Interactive text menu & switch-case engine
 │
 └── 🎛️ Control Methods (Audio API handlers)
      ├── loadSong(index) ─── Closes current clip -> Opens new stream
      ├── play() / pause() / resume() / stop() / reset()
      ├── nextSong() / previousSong() (Circular playlist navigation)
      └── changeVolume(Scanner) ─── Scales 0-100% to logarithmic Decibels (dB)
