package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiSmileSlight20: ImageVector
    get() {
        if (_EmojiSmileSlight20 != null) {
            return _EmojiSmileSlight20!!
        }
        _EmojiSmileSlight20 = ImageVector.Builder(
            name = "EmojiSmileSlight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
                moveToRelative(-0.03f, 4.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.44f, 0.9f)
                curveToRelative(0.58f, 0.29f, 1.28f, 0.43f, 1.97f, 0.43f)
                reflectiveCurveToRelative(1.39f, -0.14f, 1.97f, -0.43f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.44f, -0.9f)
                curveToRelative(-0.42f, 0.21f, -0.97f, 0.32f, -1.53f, 0.32f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.53f, -0.32f)
                close()
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, false, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                close()
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _EmojiSmileSlight20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSmileSlight20: ImageVector? = null
