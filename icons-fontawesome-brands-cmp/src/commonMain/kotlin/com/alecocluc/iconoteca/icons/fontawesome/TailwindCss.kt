package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.TailwindCss: ImageVector
    get() {
        if (_TailwindCss != null) {
            return _TailwindCss!!
        }
        _TailwindCss = ImageVector.Builder(
            name = "TailwindCss",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 64f)
                curveToRelative(-85.3f, 0f, -138.7f, 42.7f, -160f, 128f)
                curveToRelative(32f, -42.7f, 69.3f, -58.7f, 112f, -48f)
                curveToRelative(24.3f, 6.1f, 41.7f, 23.8f, 61f, 43.3f)
                curveToRelative(31.4f, 31.8f, 67.7f, 68.7f, 147f, 68.7f)
                curveToRelative(85.3f, 0f, 138.7f, -42.7f, 160f, -128f)
                curveToRelative(-32f, 42.7f, -69.3f, 58.7f, -112f, 48f)
                curveToRelative(-24.3f, -6.1f, -41.7f, -23.8f, -61f, -43.3f)
                curveToRelative(-31.4f, -31.8f, -67.7f, -68.7f, -147f, -68.7f)
                close()
                moveTo(160f, 256f)
                curveToRelative(-85.3f, 0f, -138.7f, 42.7f, -160f, 128f)
                curveToRelative(32f, -42.7f, 69.3f, -58.7f, 112f, -48f)
                curveToRelative(24.3f, 6.1f, 41.7f, 23.8f, 61f, 43.3f)
                curveToRelative(31.4f, 31.8f, 67.7f, 68.7f, 147f, 68.7f)
                curveToRelative(85.3f, 0f, 138.7f, -42.7f, 160f, -128f)
                curveToRelative(-32f, 42.7f, -69.3f, 58.7f, -112f, 48f)
                curveToRelative(-24.3f, -6.1f, -41.7f, -23.8f, -61f, -43.3f)
                curveToRelative(-31.4f, -31.8f, -67.7f, -68.7f, -147f, -68.7f)
                close()
            }
        }.build()
        return _TailwindCss!!
    }

@Suppress("ObjectPropertyName")
private var _TailwindCss: ImageVector? = null
