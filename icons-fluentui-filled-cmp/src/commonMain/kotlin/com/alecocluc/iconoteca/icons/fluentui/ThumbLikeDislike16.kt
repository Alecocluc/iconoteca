package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbLikeDislike16: ImageVector
    get() {
        if (_ThumbLikeDislike16 != null) {
            return _ThumbLikeDislike16!!
        }
        _ThumbLikeDislike16 = ImageVector.Builder(
            name = "ThumbLikeDislike16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.3f, 3.22f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -0.13f, 0.78f)
                horizontalLineToRelative(0.32f)
                curveToRelative(1.01f, 0f, 1.73f, 0.98f, 1.44f, 1.94f)
                lineToRelative(-0.76f, 2.61f)
                arcToRelative(2f, 2f, 0f, false, true, -2.5f, 1.36f)
                lineToRelative(-3.21f, -0.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.97f, -0.92f)
                lineToRelative(-0.4f, -1.06f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.67f, -1.82f)
                lineToRelative(1f, -0.57f)
                curveToRelative(0.24f, -0.14f, 0.44f, -0.34f, 0.57f, -0.59f)
                lineToRelative(1.2f, -2.24f)
                curveToRelative(0.25f, -0.44f, 0.8f, -0.88f, 1.46f, -0.7f)
                curveToRelative(0.56f, 0.16f, 0.91f, 0.5f, 1.11f, 0.94f)
                curveToRelative(0.19f, 0.4f, 0.22f, 0.85f, 0.2f, 1.24f)
                close()
                moveTo(9.82f, 12f)
                curveToRelative(-0.06f, 0.22f, -0.1f, 0.5f, -0.12f, 0.78f)
                curveToRelative(-0.03f, 0.38f, 0f, 0.83f, 0.19f, 1.24f)
                curveToRelative(0.2f, 0.43f, 0.55f, 0.78f, 1.11f, 0.93f)
                curveToRelative(0.66f, 0.2f, 1.21f, -0.25f, 1.45f, -0.7f)
                lineToRelative(1.21f, -2.23f)
                curveToRelative(0.13f, -0.25f, 0.33f, -0.46f, 0.58f, -0.6f)
                lineToRelative(1f, -0.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.65f, -1.82f)
                lineToRelative(-0.39f, -1.07f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.97f, -0.91f)
                lineToRelative(-3.2f, -0.97f)
                arcToRelative(2f, 2f, 0f, false, false, -2.5f, 1.36f)
                lineToRelative(-0.77f, 2.6f)
                curveToRelative(-0.3f, 0.97f, 0.43f, 1.95f, 1.44f, 1.95f)
                horizontalLineToRelative(0.32f)
                close()
            }
        }.build()
        return _ThumbLikeDislike16!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLikeDislike16: ImageVector? = null
