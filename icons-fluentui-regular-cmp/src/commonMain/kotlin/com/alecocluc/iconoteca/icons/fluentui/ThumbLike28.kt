package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ThumbLike28: ImageVector
    get() {
        if (_ThumbLike28 != null) {
            return _ThumbLike28!!
        }
        _ThumbLike28 = ImageVector.Builder(
            name = "ThumbLike28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.3f, 2.1f)
                curveToRelative(0.24f, -0.6f, 0.94f, -1.23f, 1.82f, -0.98f)
                curveToRelative(1.78f, 0.5f, 2.46f, 2.38f, 2.64f, 4.15f)
                curveToRelative(0.16f, 1.51f, 0f, 3.23f, -0.35f, 4.73f)
                horizontalLineToRelative(2.17f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.68f, 4.5f)
                lineToRelative(-1.23f, 6.04f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, -8.47f, 5.15f)
                lineToRelative(-7.7f, -2.2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 4.2f, 20.5f)
                lineTo(3.78f, 18f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, 1.65f, -3.08f)
                curveToRelative(4.78f, -2.42f, 6.6f, -7.06f, 8.61f, -12.16f)
                lineToRelative(0.26f, -0.66f)
                close()
                moveToRelative(1.44f, 0.5f)
                arcToRelative(0.24f, 0.24f, 0f, false, false, -0.04f, 0.06f)
                lineToRelative(-0.32f, 0.8f)
                curveToRelative(-1.94f, 4.95f, -3.97f, 10.12f, -9.27f, 12.8f)
                curveToRelative(-0.61f, 0.3f, -0.94f, 0.93f, -0.85f, 1.5f)
                lineToRelative(0.42f, 2.5f)
                curveToRelative(0.14f, 0.85f, 0.77f, 1.55f, 1.6f, 1.79f)
                lineToRelative(7.69f, 2.2f)
                curveToRelative(2.94f, 0.84f, 5.98f, -1f, 6.59f, -4f)
                lineToRelative(1.23f, -6.05f)
                curveToRelative(0.28f, -1.4f, -0.79f, -2.7f, -2.2f, -2.7f)
                horizontalLineToRelative(-3.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.72f, -0.97f)
                curveToRelative(0.47f, -1.54f, 0.72f, -3.49f, 0.55f, -5.1f)
                curveToRelative(-0.18f, -1.68f, -0.74f, -2.62f, -1.51f, -2.86f)
                lineToRelative(-0.02f, 0.02f)
                close()
            }
        }.build()
        return _ThumbLike28!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbLike28: ImageVector? = null
