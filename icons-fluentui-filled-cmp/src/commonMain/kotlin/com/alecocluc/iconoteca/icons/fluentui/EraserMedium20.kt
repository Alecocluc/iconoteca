package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EraserMedium20: ImageVector
    get() {
        if (_EraserMedium20 != null) {
            return _EraserMedium20!!
        }
        _EraserMedium20 = ImageVector.Builder(
            name = "EraserMedium20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.44f, 11.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(4.24f, 4.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(5.46f, 5.46f, 0f, false, true, -0.37f, -1.04f)
                lineTo(8.1f, 16.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0f)
                lineTo(3.15f, 12.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.69f, -1.7f)
                lineTo(9f, 14.39f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 7.84f, -4.86f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-4.24f, -4.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineTo(2.44f, 11.2f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
            }
        }.build()
        return _EraserMedium20!!
    }

@Suppress("ObjectPropertyName")
private var _EraserMedium20: ImageVector? = null
