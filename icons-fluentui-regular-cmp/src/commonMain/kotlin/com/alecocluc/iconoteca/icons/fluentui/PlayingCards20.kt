package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayingCards20: ImageVector
    get() {
        if (_PlayingCards20 != null) {
            return _PlayingCards20!!
        }
        _PlayingCards20 = ImageVector.Builder(
            name = "PlayingCards20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.07f, 13f)
                arcToRelative(2f, 2f, 0f, false, false, 1.41f, 2.46f)
                lineToRelative(5.46f, 1.47f)
                arcToRelative(2f, 2f, 0f, false, false, 2.45f, -1.41f)
                lineTo(16.93f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, -2.46f)
                lineToRelative(-5.46f, -1.47f)
                arcTo(2f, 2f, 0f, false, false, 7.6f, 3.5f)
                lineTo(5.07f, 13f)
                close()
                moveToRelative(1.67f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, true, -0.7f, -1.23f)
                lineToRelative(2.53f, -9.52f)
                arcToRelative(1f, 1f, 0f, false, true, 1.23f, -0.71f)
                lineToRelative(5.46f, 1.47f)
                arcToRelative(1f, 1f, 0f, false, true, 0.7f, 1.23f)
                lineToRelative(-2.53f, 9.52f)
                arcToRelative(1f, 1f, 0f, false, true, -1.23f, 0.7f)
                lineTo(6.74f, 14.5f)
                close()
                moveTo(4f, 10.47f)
                lineTo(2.67f, 5.51f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, -2.45f)
                lineToRelative(0.08f, -0.02f)
                arcTo(3f, 3f, 0f, false, false, 4f, 4f)
                verticalLineToRelative(0.19f)
                arcToRelative(1f, 1f, 0f, false, false, -0.36f, 1.06f)
                lineTo(4f, 6.6f)
                verticalLineToRelative(3.86f)
                close()
                moveToRelative(1f, -1.09f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(0.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.33f, 0.74f)
                lineToRelative(-0.08f, 0.31f)
                arcTo(1f, 1f, 0f, false, false, 6f, 4f)
                verticalLineToRelative(1.64f)
                lineTo(5f, 9.38f)
                close()
                moveTo(13f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-3f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _PlayingCards20!!
    }

@Suppress("ObjectPropertyName")
private var _PlayingCards20: ImageVector? = null
