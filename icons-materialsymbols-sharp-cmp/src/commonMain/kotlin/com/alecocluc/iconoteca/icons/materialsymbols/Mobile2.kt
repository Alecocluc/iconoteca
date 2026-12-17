package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Mobile2: ImageVector
    get() {
        if (_Mobile2 != null) {
            return _Mobile2!!
        }
        _Mobile2 = ImageVector.Builder(
            name = "Mobile2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 771f)
                quadTo(509f, 762f, 509f, 750f)
                quadTo(509f, 738f, 500f, 729f)
                quadTo(491f, 720f, 479f, 720f)
                quadTo(467f, 720f, 458f, 729f)
                quadTo(449f, 738f, 449f, 750f)
                quadTo(449f, 762f, 458f, 771f)
                quadTo(467f, 780f, 479f, 780f)
                quadTo(491f, 780f, 500f, 771f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _Mobile2!!
    }

@Suppress("ObjectPropertyName")
private var _Mobile2: ImageVector? = null
