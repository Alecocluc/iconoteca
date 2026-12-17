package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Package2: ImageVector
    get() {
        if (_Package2 != null) {
            return _Package2!!
        }
        _Package2 = ImageVector.Builder(
            name = "Package2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 875f)
                lineTo(450f, 497f)
                lineTo(120f, 306f)
                lineTo(120f, 685f)
                lineTo(450f, 875f)
                close()
                moveTo(510f, 875f)
                lineTo(840f, 685f)
                lineTo(840f, 305f)
                lineTo(510f, 497f)
                lineTo(510f, 875f)
                close()
                moveTo(674f, 333f)
                lineTo(807f, 256f)
                lineTo(480f, 68f)
                lineTo(346f, 145f)
                lineTo(674f, 333f)
                close()
                moveTo(480f, 446f)
                lineTo(613f, 368f)
                lineTo(285f, 180f)
                lineTo(153f, 257f)
                lineTo(480f, 446f)
                close()
            }
        }.build()
        return _Package2!!
    }

@Suppress("ObjectPropertyName")
private var _Package2: ImageVector? = null
