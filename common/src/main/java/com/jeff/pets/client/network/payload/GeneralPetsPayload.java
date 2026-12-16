/*
 * MIT License
 *
 * Copyright (c) 2026 downloadableduck
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files (the "Software"), to deal in the Software without restriction, including without limitation the rights to use, copy, modify, merge, publish, distribute, sublicense, and/or sell copies of the Software, and to permit persons to whom the Software is furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE SOFTWARE.
 */

package com.jeff.pets.client.network.payload;

import java.util.UUID;

public class GeneralPetsPayload extends Payload {
    public final UUID playerUUID;
    public final String petSpecies;
    public final String petName;
    public final String petSkin;
    public final boolean petOn;
    public final boolean isBaby;
    public final boolean shouldWander;

    public GeneralPetsPayload(String uuid, boolean petOn, String petSpecies, String petName, String petSkin, boolean isBaby, boolean shouldWander) {
        super(uuid);
        this.playerUUID = UUID.fromString(uuid);
        this.petOn = petOn;
        this.petSpecies = petSpecies;
        this.petName = petName;
        this.petSkin = petSkin;
        this.isBaby = isBaby;
        this.shouldWander = shouldWander;
    }
}
