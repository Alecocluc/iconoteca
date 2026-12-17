package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HlsOff: ImageVector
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
                lineTo(654f, 499f)
                quadTo(640f, 499f, 630f, 489f)
                quadTo(620f, 479f, 620f, 465f)
                lineTo(620f, 394f)
                quadTo(620f, 379f, 629.5f, 369.5f)
                quadTo(639f, 360f, 654f, 360f)
                lineTo(786f, 360f)
                quadTo(801f, 360f, 810.5f, 369.5f)
                quadTo(820f, 379f, 820f, 394f)
                lineTo(820f, 440f)
                lineTo(772f, 440f)
                lineTo(772f, 408f)
                lineTo(668f, 408f)
                lineTo(668f, 461f)
                lineTo(786f, 461f)
                quadTo(800f, 461f, 810f, 471f)
                quadTo(820f, 481f, 820f, 495f)
                lineTo(820f, 566f)
                quadTo(820f, 581f, 810.5f, 590.5f)
                quadTo(801f, 600f, 786f, 600f)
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
