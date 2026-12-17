package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Autoprefixer: ImageVector
    get() {
        if (_Autoprefixer != null) {
            return _Autoprefixer!!
        }
        _Autoprefixer = ImageVector.Builder(
            name = "Autoprefixer",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318.4f, 16f)
                lineToRelative(-161f, 480f)
                lineToRelative(77.5f, 0f)
                lineToRelative(25.4f, -81.4f)
                lineToRelative(119.5f, 0f)
                lineToRelative(25.2f, 81.4f)
                lineToRelative(77.5f, 0f)
                lineToRelative(-164.1f, -480f)
                close()
                moveTo(278.1f, 357.9f)
                lineToRelative(41.2f, -130.4f)
                lineToRelative(1.5f, 0f)
                lineToRelative(40.9f, 130.4f)
                lineToRelative(-83.6f, 0f)
                close()
                moveTo(640f, 405f)
                lineTo(630f, 373.6f)
                lineTo(462.1f, 358f)
                lineTo(481.5f, 414.5f)
                lineTo(640f, 405f)
                close()
                moveTo(177.9f, 358f)
                lineTo(10f, 373.7f)
                lineTo(0f, 405f)
                lineTo(158.5f, 414.4f)
                lineTo(177.9f, 358f)
                close()
            }
        }.build()
        return _Autoprefixer!!
    }

@Suppress("ObjectPropertyName")
private var _Autoprefixer: ImageVector? = null
