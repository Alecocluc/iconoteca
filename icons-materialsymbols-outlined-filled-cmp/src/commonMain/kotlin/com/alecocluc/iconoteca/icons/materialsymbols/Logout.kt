package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Logout: ImageVector
    get() {
        if (_Logout != null) {
            return _Logout!!
        }
        _Logout = ImageVector.Builder(
            name = "Logout",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(479f, 120f)
                lineTo(479f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(479f, 780f)
                lineTo(479f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(666f, 655f)
                lineTo(623f, 612f)
                lineTo(725f, 510f)
                lineTo(360f, 510f)
                lineTo(360f, 450f)
                lineTo(723f, 450f)
                lineTo(621f, 348f)
                lineTo(664f, 305f)
                lineTo(840f, 481f)
                lineTo(666f, 655f)
                close()
            }
        }.build()
        return _Logout!!
    }

@Suppress("ObjectPropertyName")
private var _Logout: ImageVector? = null
