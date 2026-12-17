package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbDislike16: ImageVector
    get() {
        if (_ThumbDislike16 != null) {
            return _ThumbDislike16!!
        }
        _ThumbDislike16 = ImageVector.Builder(
            name = "ThumbDislike16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.1f, 4.62f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.38f, -2.73f)
                lineTo(3.77f, 3.27f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 1.56f)
                lineToRelative(-0.23f, 1.2f)
                curveToRelative(-0.16f, 0.87f, 0.46f, 1.64f, 1.16f, 1.93f)
                curveToRelative(0.25f, 0.1f, 0.55f, 0.25f, 0.85f, 0.46f)
                arcToRelative(8.22f, 8.22f, 0f, false, true, 3.02f, 3.92f)
                lineToRelative(0.28f, 0.7f)
                curveToRelative(0.14f, 0.38f, 0.28f, 0.73f, 0.41f, 1f)
                curveToRelative(0.11f, 0.23f, 0.25f, 0.46f, 0.42f, 0.63f)
                curveToRelative(0.19f, 0.19f, 0.44f, 0.33f, 0.75f, 0.33f)
                curveToRelative(0.36f, 0f, 0.67f, -0.12f, 0.91f, -0.34f)
                curveToRelative(0.24f, -0.2f, 0.4f, -0.48f, 0.5f, -0.76f)
                curveToRelative(0.22f, -0.55f, 0.29f, -1.25f, 0.3f, -1.9f)
                arcToRelative(14.73f, 14.73f, 0f, false, false, -0.13f, -2f)
                horizontalLineToRelative(0.51f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.46f, -2.96f)
                lineToRelative(-0.46f, -2.42f)
                close()
            }
        }.build()
        return _ThumbDislike16!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbDislike16: ImageVector? = null
