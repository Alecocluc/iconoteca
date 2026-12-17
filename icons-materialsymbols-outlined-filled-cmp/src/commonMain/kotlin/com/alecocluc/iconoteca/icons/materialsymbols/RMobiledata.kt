package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RMobiledata: ImageVector
    get() {
        if (_RMobiledata != null) {
            return _RMobiledata!!
        }
        _RMobiledata = ImageVector.Builder(
            name = "RMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 400f)
                lineTo(80f, 80f)
                lineTo(301f, 80f)
                quadTo(325f, 80f, 343f, 98f)
                quadTo(361f, 116f, 361f, 140f)
                lineTo(361f, 225f)
                quadTo(361f, 244f, 349f, 261f)
                quadTo(337f, 278f, 304f, 282f)
                lineTo(357f, 400f)
                lineTo(278f, 400f)
                lineTo(228f, 285f)
                lineTo(140f, 285f)
                lineTo(140f, 400f)
                lineTo(80f, 400f)
                close()
                moveTo(140f, 225f)
                lineTo(301f, 225f)
                lineTo(301f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 225f)
                close()
            }
        }.build()
        return _RMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _RMobiledata: ImageVector? = null
