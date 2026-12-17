package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UTurnRight: ImageVector
    get() {
        if (_UTurnRight != null) {
            return _UTurnRight!!
        }
        _UTurnRight = ImageVector.Builder(
            name = "UTurnRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 840f)
                lineTo(252f, 354f)
                quadTo(252f, 257f, 320.5f, 188.5f)
                quadTo(389f, 120f, 486f, 120f)
                quadTo(583f, 120f, 651.5f, 188.5f)
                quadTo(720f, 257f, 720f, 354f)
                lineTo(720f, 568f)
                lineTo(810f, 478f)
                lineTo(852f, 520f)
                lineTo(690f, 682f)
                lineTo(528f, 520f)
                lineTo(570f, 478f)
                lineTo(660f, 568f)
                lineTo(660f, 354f)
                quadTo(660f, 282f, 609f, 231f)
                quadTo(558f, 180f, 486f, 180f)
                quadTo(414f, 180f, 363f, 231f)
                quadTo(312f, 282f, 312f, 354f)
                lineTo(312f, 840f)
                lineTo(252f, 840f)
                close()
            }
        }.build()
        return _UTurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _UTurnRight: ImageVector? = null
