package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Check: ImageVector
    get() {
        if (_Check != null) {
            return _Check!!
        }
        _Check = ImageVector.Builder(
            name = "Check",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(378f, 628f)
                lineTo(741f, 265f)
                quadTo(750f, 256f, 762.5f, 256f)
                quadTo(775f, 256f, 784f, 265f)
                quadTo(793f, 274f, 793f, 286.5f)
                quadTo(793f, 299f, 784f, 308f)
                lineTo(399f, 693f)
                quadTo(390f, 702f, 378f, 702f)
                quadTo(366f, 702f, 357f, 693f)
                lineTo(175f, 511f)
                quadTo(166f, 502f, 166.5f, 489.5f)
                quadTo(167f, 477f, 176f, 468f)
                quadTo(185f, 459f, 197.5f, 459f)
                quadTo(210f, 459f, 219f, 468f)
                lineTo(378f, 628f)
                close()
            }
        }.build()
        return _Check!!
    }

@Suppress("ObjectPropertyName")
private var _Check: ImageVector? = null
