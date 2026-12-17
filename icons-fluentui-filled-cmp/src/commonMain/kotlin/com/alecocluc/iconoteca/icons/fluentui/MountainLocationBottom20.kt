package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MountainLocationBottom20: ImageVector
    get() {
        if (_MountainLocationBottom20 != null) {
            return _MountainLocationBottom20!!
        }
        _MountainLocationBottom20 = ImageVector.Builder(
            name = "MountainLocationBottom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.19f, 2.78f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.62f, 0f)
                lineToRelative(5.37f, 5.65f)
                arcTo(3f, 3f, 0f, false, true, 18f, 10.5f)
                verticalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-4.32f)
                curveToRelative(0.27f, -0.4f, 0.56f, -0.85f, 0.8f, -1.3f)
                curveToRelative(0.24f, -0.47f, 0.52f, -1.1f, 0.52f, -1.7f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                curveToRelative(0f, 0.6f, 0.28f, 1.23f, 0.53f, 1.7f)
                curveToRelative(0.23f, 0.45f, 0.52f, 0.9f, 0.79f, 1.3f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4.5f)
                arcToRelative(3f, 3f, 0f, false, true, 0.82f, -2.07f)
                lineTo(8.2f, 2.78f)
                close()
                moveToRelative(2.9f, 0.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.18f, 0f)
                lineToRelative(-3.23f, 3.4f)
                curveToRelative(0.77f, 0.5f, 1.4f, 0.7f, 1.96f, 0.74f)
                curveToRelative(0.66f, 0.04f, 1.26f, -0.13f, 1.92f, -0.4f)
                lineToRelative(0.7f, -0.3f)
                curveToRelative(0.9f, -0.4f, 1.93f, -0.88f, 3.2f, -0.95f)
                lineToRelative(-2.37f, -2.5f)
                close()
                moveToRelative(-2.7f, 11.7f)
                curveToRelative(0.25f, 0.49f, 0.57f, 1f, 0.87f, 1.42f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.48f, 0f)
                curveToRelative(0.3f, -0.42f, 0.62f, -0.93f, 0.87f, -1.41f)
                curveToRelative(0.23f, -0.45f, 0.39f, -0.88f, 0.39f, -1.19f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                curveToRelative(0f, 0.31f, 0.16f, 0.74f, 0.4f, 1.19f)
                close()
                moveToRelative(2.37f, -0.53f)
                arcToRelative(1f, 1f, 0f, true, true, -1.52f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.52f, 1.3f)
                close()
            }
        }.build()
        return _MountainLocationBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _MountainLocationBottom20: ImageVector? = null
