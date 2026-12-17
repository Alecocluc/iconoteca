package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EditArrowDown: ImageVector
    get() {
        if (_EditArrowDown != null) {
            return _EditArrowDown!!
        }
        _EditArrowDown = ImageVector.Builder(
            name = "EditArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 800f)
                lineTo(663f, 671f)
                lineTo(705f, 629f)
                lineTo(761f, 685f)
                lineTo(761f, 160f)
                lineTo(821f, 160f)
                lineTo(821f, 686f)
                lineTo(878f, 629f)
                lineTo(920f, 671f)
                lineTo(792f, 800f)
                close()
                moveTo(120f, 716f)
                lineTo(120f, 562f)
                lineTo(429f, 252f)
                quadTo(447f, 234f, 472f, 234f)
                quadTo(497f, 234f, 514f, 252f)
                lineTo(582f, 321f)
                quadTo(599f, 338f, 599f, 363f)
                quadTo(599f, 388f, 582f, 405f)
                lineTo(273f, 716f)
                lineTo(120f, 716f)
                close()
                moveTo(180f, 656f)
                lineTo(249f, 656f)
                lineTo(427f, 475f)
                lineTo(393f, 441f)
                lineTo(359f, 407f)
                lineTo(180f, 586f)
                lineTo(180f, 656f)
                close()
                moveTo(471f, 433f)
                lineTo(403f, 364f)
                lineTo(471f, 433f)
                close()
            }
        }.build()
        return _EditArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _EditArrowDown: ImageVector? = null
