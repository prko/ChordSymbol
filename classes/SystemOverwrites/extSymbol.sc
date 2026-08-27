+ Symbol {
    // work out wether or not this is a rest or not
    isRest {
        ^this.isMap.not
        and: { ^NoteSymbol.restNames.findMatch(this).notNil }
        and: { ^NoteSymbol.asNote(this).asArray[0] }
        and: { ^ChordSymbol.asNotes(this)[0] == \ }
    }
}
