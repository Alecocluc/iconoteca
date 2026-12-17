package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiAngry24: ImageVector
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
                moveToRelative(0f, 1.5f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, 0f, 17f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(1.63f, 0f, 3.16f, 0.65f, 4.28f, 1.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.07f, 1.04f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, -6.43f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.07f, -1.04f)
                arcTo(5.98f, 5.98f, 0f, false, true, 12f, 13.5f)
                close()
                moveTo(7.16f, 6.78f)
                curveToRelative(0.24f, -0.3f, 0.65f, -0.36f, 0.97f, -0.18f)
                lineToRelative(0.09f, 0.06f)
                lineToRelative(2.5f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.47f, 1.34f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.71f, -1.16f)
                lineToRelative(-1.26f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.12f, -1.06f)
                close()
                moveToRelative(6.12f, 1.88f)
                lineToRelative(2.5f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.02f, 1.1f)
                lineToRelative(-0.08f, 0.07f)
                lineToRelative(-1.26f, 1f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.7f, 1.3f)
                verticalLineTo(10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.55f, -1.26f)
                lineToRelative(0.07f, -0.08f)
                lineToRelative(2.5f, -2f)
                lineToRelative(-2.5f, 2f)
                close()
            }
        }.build()
        return _EmojiAngry24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiAngry24: ImageVector? = null
