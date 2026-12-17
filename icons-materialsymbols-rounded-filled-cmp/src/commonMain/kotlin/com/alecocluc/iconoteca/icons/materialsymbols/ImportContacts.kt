package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ImportContacts: ImageVector
    get() {
        if (_ImportContacts != null) {
            return _ImportContacts!!
        }
        _ImportContacts = ImageVector.Builder(
            name = "ImportContacts",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 710f)
                quadTo(562f, 685f, 610f, 672.5f)
                quadTo(658f, 660f, 712f, 660f)
                quadTo(750f, 660f, 790.5f, 666f)
                quadTo(831f, 672f, 860f, 682f)
                lineTo(860f, 253f)
                quadTo(826f, 236f, 788f, 228f)
                quadTo(750f, 220f, 712f, 220f)
                quadTo(658f, 220f, 607.5f, 236.5f)
                quadTo(557f, 253f, 512f, 283f)
                lineTo(512f, 710f)
                close()
                moveTo(467.5f, 787.5f)
                quadTo(461f, 786f, 456f, 782f)
                quadTo(409f, 753f, 356f, 737f)
                quadTo(303f, 721f, 248f, 721f)
                quadTo(211f, 721f, 176f, 730f)
                quadTo(141f, 739f, 106f, 752f)
                quadTo(83f, 763f, 61.5f, 749f)
                quadTo(40f, 735f, 40f, 709f)
                lineTo(40f, 246f)
                quadTo(40f, 231f, 47f, 218.5f)
                quadTo(54f, 206f, 68f, 199f)
                quadTo(110f, 179f, 155.5f, 169.5f)
                quadTo(201f, 160f, 248f, 160f)
                quadTo(311f, 160f, 370.5f, 177f)
                quadTo(430f, 194f, 482f, 229f)
                quadTo(533f, 194f, 591.5f, 177f)
                quadTo(650f, 160f, 712f, 160f)
                quadTo(759f, 160f, 804f, 169.5f)
                quadTo(849f, 179f, 891f, 199f)
                quadTo(905f, 206f, 912.5f, 218.5f)
                quadTo(920f, 231f, 920f, 246f)
                lineTo(920f, 709f)
                quadTo(920f, 737f, 897.5f, 751.5f)
                quadTo(875f, 766f, 853f, 752f)
                quadTo(819f, 738f, 784f, 729.5f)
                quadTo(749f, 721f, 712f, 721f)
                quadTo(658f, 721f, 606f, 737f)
                quadTo(554f, 753f, 508f, 782f)
                quadTo(503f, 786f, 496.5f, 787.5f)
                quadTo(490f, 789f, 482f, 789f)
                quadTo(474f, 789f, 467.5f, 787.5f)
                close()
            }
        }.build()
        return _ImportContacts!!
    }

@Suppress("ObjectPropertyName")
private var _ImportContacts: ImageVector? = null
