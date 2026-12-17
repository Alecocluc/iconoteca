package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.DartLang: ImageVector
    get() {
        if (_DartLang != null) {
            return _DartLang!!
        }
        _DartLang = ImageVector.Builder(
            name = "DartLang",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(378.6f, 78.9f)
                curveToRelative(-2.8f, -0.1f, -5.6f, -0.2f, -8.5f, -0.2f)
                lineToRelative(-264.1f, 0f)
                lineToRelative(143.2f, -72f)
                curveToRelative(7.4f, -4.4f, 18.8f, -6.7f, 30.4f, -6.7f)
                curveToRelative(13.5f, 0f, 29.4f, 9.2f, 37f, 16.8f)
                lineToRelative(62f, 62f)
                lineToRelative(0f, 0.1f)
                close()
                moveTo(107.3f, 96.5f)
                lineToRelative(262.8f, 0f)
                curveToRelative(16f, 0f, 25.4f, 1.4f, 35.4f, 9.3f)
                lineToRelative(106.5f, 106.4f)
                lineToRelative(0f, 208.8f)
                lineToRelative(-79.3f, 0.7f)
                lineToRelative(-325.4f, -325.2f)
                close()
                moveTo(96.5f, 373f)
                lineToRelative(0f, -262.2f)
                lineToRelative(323.8f, 323.8f)
                lineToRelative(0.7f, 77.4f)
                lineToRelative(-212.2f, 0f)
                lineToRelative(-98.1f, -98.2f)
                curveTo(99.4f, 402.5f, 96.5f, 398.5f, 96.5f, 373f)
                close()
                moveTo(78.7f, 105.3f)
                lineToRelative(0f, 267.7f)
                curveToRelative(0f, 3.3f, 0.1f, 6.3f, 0.2f, 9.1f)
                lineToRelative(-62f, -62f)
                curveTo(6.5f, 309.3f, 0f, 294.3f, 0f, 279.6f)
                curveTo(0f, 272.8f, 3.9f, 262.1f, 6.7f, 256f)
                lineToRelative(72f, -150.7f)
                close()
            }
        }.build()
        return _DartLang!!
    }

@Suppress("ObjectPropertyName")
private var _DartLang: ImageVector? = null
