package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UTurnLeft: ImageVector
    get() {
        if (_UTurnLeft != null) {
            return _UTurnLeft!!
        }
        _UTurnLeft = ImageVector.Builder(
            name = "UTurnLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 840f)
                lineTo(660f, 354f)
                quadTo(660f, 282f, 609f, 231f)
                quadTo(558f, 180f, 486f, 180f)
                quadTo(414f, 180f, 363f, 231f)
                quadTo(312f, 282f, 312f, 354f)
                lineTo(312f, 568f)
                lineTo(402f, 478f)
                lineTo(444f, 520f)
                lineTo(282f, 682f)
                lineTo(120f, 520f)
                lineTo(162f, 478f)
                lineTo(252f, 568f)
                lineTo(252f, 354f)
                quadTo(252f, 257f, 320.5f, 188.5f)
                quadTo(389f, 120f, 486f, 120f)
                quadTo(583f, 120f, 651.5f, 188.5f)
                quadTo(720f, 257f, 720f, 354f)
                lineTo(720f, 840f)
                lineTo(660f, 840f)
                close()
            }
        }.build()
        return _UTurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _UTurnLeft: ImageVector? = null
