package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SquareDot: ImageVector
    get() {
        if (_SquareDot != null) {
            return _SquareDot!!
        }
        _SquareDot = ImageVector.Builder(
            name = "SquareDot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(480f, 635f)
                quadTo(415f, 635f, 370f, 590f)
                quadTo(325f, 545f, 325f, 480f)
                quadTo(325f, 415f, 370f, 370f)
                quadTo(415f, 325f, 480f, 325f)
                quadTo(545f, 325f, 590f, 370f)
                quadTo(635f, 415f, 635f, 480f)
                quadTo(635f, 545f, 590f, 590f)
                quadTo(545f, 635f, 480f, 635f)
                close()
            }
        }.build()
        return _SquareDot!!
    }

@Suppress("ObjectPropertyName")
private var _SquareDot: ImageVector? = null
