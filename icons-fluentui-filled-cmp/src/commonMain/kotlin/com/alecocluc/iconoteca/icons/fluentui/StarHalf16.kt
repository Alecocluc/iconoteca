package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StarHalf16: ImageVector
    get() {
        if (_StarHalf16 != null) {
            return _StarHalf16!!
        }
        _StarHalf16 = ImageVector.Builder(
            name = "StarHalf16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1.6f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, -0.8f, 0.5f)
                lineTo(5.66f, 5.18f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineTo(8f, 12.35f)
                verticalLineTo(1.6f)
                close()
            }
        }.build()
        return _StarHalf16!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf16: ImageVector? = null
