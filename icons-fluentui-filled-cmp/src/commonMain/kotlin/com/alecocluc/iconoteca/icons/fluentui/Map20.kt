package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Map20: ImageVector
    get() {
        if (_Map20 != null) {
            return _Map20!!
        }
        _Map20 = ImageVector.Builder(
            name = "Map20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 6.04f)
                lineToRelative(-4f, -2.8f)
                verticalLineToRelative(10.72f)
                lineToRelative(4f, 2.8f)
                verticalLineTo(6.04f)
                close()
                moveToRelative(1f, 10.72f)
                lineToRelative(4.79f, -3.35f)
                arcTo(0.5f, 0.5f, 0f, false, false, 18f, 13f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.79f, -0.41f)
                lineTo(13f, 6.04f)
                verticalLineToRelative(10.72f)
                close()
                moveTo(2.21f, 6.59f)
                lineTo(7f, 3.24f)
                verticalLineToRelative(10.72f)
                lineToRelative(-4.21f, 2.95f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2f, 16.5f)
                verticalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.21f, -0.41f)
                close()
            }
        }.build()
        return _Map20!!
    }

@Suppress("ObjectPropertyName")
private var _Map20: ImageVector? = null
