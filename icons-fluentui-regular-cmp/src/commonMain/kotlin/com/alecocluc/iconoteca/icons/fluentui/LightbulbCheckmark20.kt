package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbCheckmark20: ImageVector
    get() {
        if (_LightbulbCheckmark20 != null) {
            return _LightbulbCheckmark20!!
        }
        _LightbulbCheckmark20 = ImageVector.Builder(
            name = "LightbulbCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(13.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-1.84f, 7.33f)
                arcToRelative(8.2f, 8.2f, 0f, false, true, -1.21f, 1.41f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.15f, 0.22f)
                lineToRelative(-0.02f, 0.08f)
                lineToRelative(-0.94f, 3.92f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.38f)
                lineToRelative(-1.9f, 0.01f)
                curveToRelative(-0.81f, 0f, -1.53f, -0.52f, -1.77f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.93f, -3.91f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.17f, -0.3f)
                arcTo(6.32f, 6.32f, 0f, false, true, 4f, 8.04f)
                lineTo(4f, 7.8f)
                verticalLineToRelative(-0.2f)
                arcTo(5.91f, 5.91f, 0f, false, true, 10.25f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.66f, 1.02f)
                arcToRelative(4.9f, 4.9f, 0f, false, false, -4.57f, 4.4f)
                lineToRelative(-0.02f, 0.2f)
                verticalLineTo(8f)
                curveToRelative(0.06f, 1.3f, 0.68f, 2.52f, 1.9f, 3.67f)
                curveToRelative(0.18f, 0.17f, 0.32f, 0.4f, 0.4f, 0.64f)
                lineToRelative(0.05f, 0.15f)
                lineToRelative(0.37f, 1.54f)
                horizontalLineToRelative(4.57f)
                lineToRelative(0.38f, -1.61f)
                lineToRelative(0.05f, -0.16f)
                curveToRelative(0.09f, -0.21f, 0.22f, -0.4f, 0.39f, -0.56f)
                curveToRelative(0.25f, -0.24f, 0.47f, -0.48f, 0.67f, -0.72f)
                curveToRelative(0.4f, 0.06f, 0.82f, 0.06f, 1.23f, 0.03f)
                close()
                moveTo(7.96f, 15f)
                lineToRelative(0.31f, 1.33f)
                lineToRelative(0.03f, 0.1f)
                curveToRelative(0.1f, 0.3f, 0.38f, 0.52f, 0.71f, 0.56f)
                lineToRelative(0.12f, 0.01f)
                horizontalLineToRelative(1.81f)
                arcToRelative(0.86f, 0.86f, 0f, false, false, 0.75f, -0.53f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(0.32f, -1.37f)
                horizontalLineTo(7.96f)
                close()
            }
        }.build()
        return _LightbulbCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCheckmark20: ImageVector? = null
