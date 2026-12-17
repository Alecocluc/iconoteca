package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Remove: ImageVector
    get() {
        if (_Remove != null) {
            return _Remove!!
        }
        _Remove = ImageVector.Builder(
            name = "Remove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 510f)
                quadTo(217.25f, 510f, 208.63f, 501.32f)
                quadTo(200f, 492.65f, 200f, 479.82f)
                quadTo(200f, 467f, 208.63f, 458.5f)
                quadTo(217.25f, 450f, 230f, 450f)
                lineTo(730f, 450f)
                quadTo(742.75f, 450f, 751.38f, 458.68f)
                quadTo(760f, 467.35f, 760f, 480.18f)
                quadTo(760f, 493f, 751.38f, 501.5f)
                quadTo(742.75f, 510f, 730f, 510f)
                lineTo(230f, 510f)
                close()
            }
        }.build()
        return _Remove!!
    }

@Suppress("ObjectPropertyName")
private var _Remove: ImageVector? = null
