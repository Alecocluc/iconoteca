package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Destruction: ImageVector
    get() {
        if (_Destruction != null) {
            return _Destruction!!
        }
        _Destruction = ImageVector.Builder(
            name = "Destruction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 560f)
                lineTo(840f, 560f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(252f, 501f)
                lineTo(63f, 392f)
                lineTo(305f, 351f)
                lineTo(240f, 112f)
                lineTo(441f, 256f)
                lineTo(562f, 39f)
                lineTo(603f, 284f)
                lineTo(839f, 218f)
                lineTo(697f, 421f)
                lineTo(836f, 501f)
                lineTo(252f, 501f)
                close()
            }
        }.build()
        return _Destruction!!
    }

@Suppress("ObjectPropertyName")
private var _Destruction: ImageVector? = null
