package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PlayingCards20: ImageVector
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
                moveTo(5f, 4f)
                verticalLineToRelative(5.38f)
                lineToRelative(1.77f, -6.64f)
                curveToRelative(0.07f, -0.27f, 0.19f, -0.52f, 0.34f, -0.74f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveTo(2.67f, 5.5f)
                lineTo(4f, 10.48f)
                verticalLineTo(4f)
                arcToRelative(3f, 3f, 0f, false, true, 0.16f, -0.96f)
                lineToRelative(-0.08f, 0.02f)
                arcTo(2f, 2f, 0f, false, false, 2.67f, 5.5f)
                close()
                moveTo(13f, 6f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(-3f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _PlayingCards20!!
    }

@Suppress("ObjectPropertyName")
private var _PlayingCards20: ImageVector? = null
