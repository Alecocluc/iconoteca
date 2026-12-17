package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Destruction: ImageVector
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
                moveTo(190f, 880f)
                quadTo(161f, 880f, 140.5f, 859.5f)
                quadTo(120f, 839f, 120f, 810f)
                lineTo(120f, 630f)
                quadTo(120f, 601f, 140.5f, 580.5f)
                quadTo(161f, 560f, 190f, 560f)
                lineTo(770f, 560f)
                quadTo(799f, 560f, 819.5f, 580.5f)
                quadTo(840f, 601f, 840f, 630f)
                lineTo(840f, 810f)
                quadTo(840f, 839f, 819.5f, 859.5f)
                quadTo(799f, 880f, 770f, 880f)
                lineTo(190f, 880f)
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
