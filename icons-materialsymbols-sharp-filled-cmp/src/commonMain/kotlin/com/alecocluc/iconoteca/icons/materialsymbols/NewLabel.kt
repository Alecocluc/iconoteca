package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NewLabel: ImageVector
    get() {
        if (_NewLabel != null) {
            return _NewLabel!!
        }
        _NewLabel = ImageVector.Builder(
            name = "NewLabel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(409f, 800f)
                quadTo(424f, 775f, 432f, 747.12f)
                quadTo(440f, 719.25f, 440f, 690f)
                quadTo(440f, 602.5f, 378.75f, 541.25f)
                quadTo(317.5f, 480f, 230f, 480f)
                quadTo(187.48f, 480f, 148.74f, 496.5f)
                quadTo(110f, 513f, 80f, 543f)
                lineTo(80f, 160f)
                lineTo(640.7f, 160f)
                lineTo(881f, 480f)
                lineTo(642f, 800f)
                lineTo(409f, 800f)
                close()
                moveTo(200f, 840f)
                lineTo(200f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 660f)
                lineTo(200f, 660f)
                lineTo(200f, 540f)
                lineTo(260f, 540f)
                lineTo(260f, 660f)
                lineTo(380f, 660f)
                lineTo(380f, 720f)
                lineTo(260f, 720f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
                close()
            }
        }.build()
        return _NewLabel!!
    }

@Suppress("ObjectPropertyName")
private var _NewLabel: ImageVector? = null
