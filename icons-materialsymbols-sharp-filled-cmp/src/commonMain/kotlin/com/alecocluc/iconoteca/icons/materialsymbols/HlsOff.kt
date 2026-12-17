package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HlsOff: ImageVector
    get() {
        if (_HlsOff != null) {
            return _HlsOff!!
        }
        _HlsOff = ImageVector.Builder(
            name = "HlsOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(685f, 600f)
                lineTo(637f, 552f)
                lineTo(772f, 552f)
                lineTo(772f, 499f)
                lineTo(620f, 499f)
                lineTo(620f, 360f)
                lineTo(820f, 360f)
                lineTo(820f, 440f)
                lineTo(772f, 440f)
                lineTo(772f, 408f)
                lineTo(668f, 408f)
                lineTo(668f, 461f)
                lineTo(820f, 461f)
                lineTo(820f, 600f)
                lineTo(685f, 600f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(168f, 360f)
                lineTo(168f, 449f)
                lineTo(266f, 449f)
                lineTo(266f, 360f)
                lineTo(314f, 360f)
                lineTo(314f, 600f)
                lineTo(266f, 600f)
                lineTo(266f, 497f)
                lineTo(168f, 497f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(813f, 899f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(396f, 600f)
                lineTo(396f, 438f)
                lineTo(444f, 486f)
                lineTo(444f, 552f)
                lineTo(510f, 552f)
                lineTo(558f, 600f)
                lineTo(396f, 600f)
                close()
            }
        }.build()
        return _HlsOff!!
    }

@Suppress("ObjectPropertyName")
private var _HlsOff: ImageVector? = null
