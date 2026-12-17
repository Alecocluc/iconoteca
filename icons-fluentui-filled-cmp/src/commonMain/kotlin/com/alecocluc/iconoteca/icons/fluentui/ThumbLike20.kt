package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ThumbLike20: ImageVector
    get() {
        if (_ThumbLike20 != null) {
            return _ThumbLike20!!
        }
        _ThumbLike20 = ImageVector.Builder(
            name = "ThumbLike20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.48f, 1.7f)
                curveToRelative(-0.8f, -0.83f, -2.09f, -0.38f, -2.43f, 0.6f)
                curveToRelative(-0.28f, 0.8f, -0.64f, 1.77f, -1f, 2.48f)
                curveTo(8f, 6.9f, 7.38f, 8.1f, 5.67f, 9.63f)
                curveToRelative(-0.23f, 0.2f, -0.52f, 0.36f, -0.84f, 0.49f)
                curveToRelative(-1.13f, 0.44f, -2.2f, 1.61f, -1.91f, 3f)
                lineToRelative(0.35f, 1.77f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.8f, 1.92f)
                lineToRelative(5.6f, 1.52f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 5.6f, -3.53f)
                lineToRelative(0.69f, -3.76f)
                arcTo(3f, 3f, 0f, false, false, 14f, 7.5f)
                horizontalLineToRelative(-0.89f)
                lineToRelative(0.01f, -0.05f)
                curveToRelative(0.08f, -0.41f, 0.18f, -0.97f, 0.24f, -1.59f)
                curveToRelative(0.07f, -0.6f, 0.1f, -1.28f, 0.05f, -1.9f)
                arcToRelative(3.68f, 3.68f, 0f, false, false, -0.5f, -1.74f)
                arcToRelative(4.16f, 4.16f, 0f, false, false, -0.44f, -0.52f)
                close()
            }
        }.build()
        return _ThumbLike20!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLike20: ImageVector? = null
