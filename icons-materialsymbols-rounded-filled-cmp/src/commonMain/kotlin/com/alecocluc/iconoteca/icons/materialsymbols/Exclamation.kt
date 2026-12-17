package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Exclamation: ImageVector
    get() {
        if (_Exclamation != null) {
            return _Exclamation!!
        }
        _Exclamation = ImageVector.Builder(
            name = "Exclamation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 571.37f)
                quadTo(450f, 562.75f, 450f, 550f)
                lineTo(450f, 230f)
                quadTo(450f, 217.25f, 458.68f, 208.62f)
                quadTo(467.35f, 200f, 480.18f, 200f)
                quadTo(493f, 200f, 501.5f, 208.62f)
                quadTo(510f, 217.25f, 510f, 230f)
                lineTo(510f, 550f)
                quadTo(510f, 562.75f, 501.32f, 571.37f)
                quadTo(492.65f, 580f, 479.82f, 580f)
                quadTo(467f, 580f, 458.5f, 571.37f)
                close()
                moveTo(458.5f, 751.32f)
                quadTo(450f, 742.65f, 450f, 729.82f)
                quadTo(450f, 717f, 458.68f, 708.5f)
                quadTo(467.35f, 700f, 480.18f, 700f)
                quadTo(493f, 700f, 501.5f, 708.68f)
                quadTo(510f, 717.35f, 510f, 730.18f)
                quadTo(510f, 743f, 501.32f, 751.5f)
                quadTo(492.65f, 760f, 479.82f, 760f)
                quadTo(467f, 760f, 458.5f, 751.32f)
                close()
            }
        }.build()
        return _Exclamation!!
    }

@Suppress("ObjectPropertyName")
private var _Exclamation: ImageVector? = null
