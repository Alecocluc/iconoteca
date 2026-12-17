package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiAngry24: ImageVector
    get() {
        if (_EmojiAngry24 != null) {
            return _EmojiAngry24!!
        }
        _EmojiAngry24 = ImageVector.Builder(
            name = "EmojiAngry24",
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
                curveToRelative(-1.63f, 0f, -3.17f, 0.66f, -4.29f, 1.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.07f, 1.05f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 6.43f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.07f, -1.06f)
                arcTo(5.98f, 5.98f, 0f, false, false, 12f, 13.5f)
                close()
                moveTo(8.22f, 6.66f)
                lineToRelative(-0.1f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.92f, 1.16f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(1.26f, 1f)
                arcTo(1.25f, 1.25f, 0f, true, false, 10.25f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.55f, -1.26f)
                lineToRelative(-0.08f, -0.08f)
                lineToRelative(-2.5f, -2f)
                lineToRelative(-0.1f, -0.06f)
                lineToRelative(0.1f, 0.06f)
                close()
                moveToRelative(8.62f, 0.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.97f, -0.18f)
                lineToRelative(-0.09f, 0.06f)
                lineToRelative(-2.5f, 2f)
                lineToRelative(-0.08f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.44f, 1.25f)
                horizontalLineToRelative(0.11f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.83f, -1.1f)
                lineToRelative(-0.12f, -0.05f)
                lineToRelative(1.26f, -1f)
                lineToRelative(0.08f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.04f, -0.98f)
                close()
            }
        }.build()
        return _EmojiAngry24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAngry24: ImageVector? = null
