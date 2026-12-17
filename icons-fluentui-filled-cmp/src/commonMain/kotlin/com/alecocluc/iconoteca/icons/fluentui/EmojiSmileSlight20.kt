package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSmileSlight20: ImageVector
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
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(8.5f, 8.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(4f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(-4.03f, 5.55f)
                curveToRelative(0.42f, 0.21f, 0.97f, 0.32f, 1.53f, 0.32f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.53f, -0.32f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.44f, 0.9f)
                curveToRelative(-0.58f, 0.29f, -1.28f, 0.43f, -1.97f, 0.43f)
                reflectiveCurveToRelative(-1.39f, -0.14f, -1.97f, -0.43f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.44f, -0.9f)
                close()
            }
        }.build()
        return _EmojiSmileSlight20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSmileSlight20: ImageVector? = null
