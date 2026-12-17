package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Hls: ImageVector
    get() {
        if (_Hls != null) {
            return _Hls!!
        }
        _Hls = ImageVector.Builder(
            name = "Hls",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(396f, 600f)
                lineTo(396f, 360f)
                lineTo(444f, 360f)
                lineTo(444f, 552f)
                lineTo(564f, 552f)
                lineTo(564f, 600f)
                lineTo(396f, 600f)
                close()
                moveTo(620f, 600f)
                lineTo(620f, 520f)
                lineTo(668f, 520f)
                lineTo(668f, 552f)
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
                lineTo(620f, 600f)
                close()
            }
        }.build()
        return _Hls!!
    }

@Suppress("ObjectPropertyName")
private var _Hls: ImageVector? = null
