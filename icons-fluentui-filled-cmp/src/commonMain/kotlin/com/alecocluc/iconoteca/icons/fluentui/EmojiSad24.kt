package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiSad24: ImageVector
    get() {
        if (_EmojiSad24 != null) {
            return _EmojiSad24!!
        }
        _EmojiSad24 = ImageVector.Builder(
            name = "EmojiSad24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 11.5f)
                curveToRelative(-1.63f, 0f, -3.17f, 0.65f, -4.29f, 1.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.07f, 1.05f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 6.43f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.07f, -1.06f)
                arcTo(5.98f, 5.98f, 0f, false, false, 12f, 13.5f)
                close()
                moveTo(9f, 8.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _EmojiSad24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSad24: ImageVector? = null
