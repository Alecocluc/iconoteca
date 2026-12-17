package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatMultipleHeart32: ImageVector
    get() {
        if (_ChatMultipleHeart32 != null) {
            return _ChatMultipleHeart32!!
        }
        _ChatMultipleHeart32 = ImageVector.Builder(
            name = "ChatMultipleHeart32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 3f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, -9.4f, 15.19f)
                lineTo(2.05f, 22.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.84f, 1.83f)
                lineTo(7.8f, 22.9f)
                arcTo(10.5f, 10.5f, 0f, true, false, 12.5f, 3f)
                close()
                moveToRelative(1.95f, 22.34f)
                arcToRelative(12.08f, 12.08f, 0f, false, true, -2.8f, 0.13f)
                arcToRelative(10.47f, 10.47f, 0f, false, false, 12.55f, 2.42f)
                lineToRelative(3.91f, 1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.84f, -1.83f)
                lineToRelative(-1.05f, -3.92f)
                arcTo(10.44f, 10.44f, 0f, false, false, 30f, 18.5f)
                curveToRelative(0f, -4.36f, -2.66f, -8.1f, -6.45f, -9.7f)
                curveToRelative(0.36f, 0.86f, 0.63f, 1.77f, 0.79f, 2.7f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, 2.61f, 11.09f)
                arcToRelative(1f, 1f, 0f, false, false, -0.09f, 0.74f)
                lineToRelative(0.93f, 3.46f)
                lineToRelative(-3.45f, -0.93f)
                arcToRelative(1f, 1f, 0f, false, false, -0.75f, 0.1f)
                arcToRelative(8.46f, 8.46f, 0f, false, true, -9.14f, -0.62f)
                close()
                moveToRelative(-2.37f, -14.96f)
                lineToRelative(0.42f, 0.4f)
                lineToRelative(0.4f, -0.4f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 4.23f, 4.2f)
                lineToRelative(-4.29f, 4.29f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, -0.65f, 0f)
                lineToRelative(-4.31f, -4.3f)
                arcToRelative(2.96f, 2.96f, 0f, true, true, 4.2f, -4.2f)
                close()
            }
        }.build()
        return _ChatMultipleHeart32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatMultipleHeart32: ImageVector? = null
