package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LtePlusMobiledata: ImageVector
    get() {
        if (_LtePlusMobiledata != null) {
            return _LtePlusMobiledata!!
        }
        _LtePlusMobiledata = ImageVector.Builder(
            name = "LtePlusMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 640f)
                lineTo(40f, 320f)
                lineTo(100f, 320f)
                lineTo(100f, 580f)
                lineTo(223f, 580f)
                lineTo(223f, 640f)
                lineTo(40f, 640f)
                close()
                moveTo(297f, 640f)
                lineTo(297f, 380f)
                lineTo(213f, 380f)
                lineTo(213f, 320f)
                lineTo(441f, 320f)
                lineTo(441f, 380f)
                lineTo(357f, 380f)
                lineTo(357f, 640f)
                lineTo(297f, 640f)
                close()
                moveTo(497f, 640f)
                lineTo(497f, 320f)
                lineTo(680f, 320f)
                lineTo(680f, 380f)
                lineTo(557f, 380f)
                lineTo(557f, 450f)
                lineTo(680f, 450f)
                lineTo(680f, 510f)
                lineTo(557f, 510f)
                lineTo(557f, 580f)
                lineTo(680f, 580f)
                lineTo(680f, 640f)
                lineTo(497f, 640f)
                close()
                moveTo(816f, 594f)
                lineTo(816f, 510f)
                lineTo(732f, 510f)
                lineTo(732f, 450f)
                lineTo(816f, 450f)
                lineTo(816f, 366f)
                lineTo(876f, 366f)
                lineTo(876f, 450f)
                lineTo(960f, 450f)
                lineTo(960f, 510f)
                lineTo(876f, 510f)
                lineTo(876f, 594f)
                lineTo(816f, 594f)
                close()
            }
        }.build()
        return _LtePlusMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _LtePlusMobiledata: ImageVector? = null
