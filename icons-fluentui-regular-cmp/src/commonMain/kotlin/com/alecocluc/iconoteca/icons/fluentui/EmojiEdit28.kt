package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiEdit28: ImageVector
    get() {
        if (_EmojiEdit28 != null) {
            return _EmojiEdit28!!
        }
        _EmojiEdit28 = ImageVector.Builder(
            name = "EmojiEdit28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 13f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(12f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-3.67f, 5.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, 0.2f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0.25f, 0.3f)
                arcTo(5.92f, 5.92f, 0f, false, false, 14f, 19.5f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, 4.62f, -2.16f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.72f, -0.32f)
                lineToRelative(-3.85f, 3.85f)
                curveToRelative(-0.47f, 0.09f, -0.96f, 0.14f, -1.5f, 0.14f)
                arcToRelative(7.42f, 7.42f, 0f, false, true, -5.86f, -2.81f)
                verticalLineToRelative(-0.01f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.2f, -1.05f)
                close()
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 10.45f, 9.51f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 1.53f, 0.24f)
                arcTo(12f, 12f, 0f, true, false, 13f, 25.95f)
                curveToRelative(0f, -0.17f, 0.02f, -0.36f, 0.06f, -0.54f)
                lineToRelative(0.24f, -0.93f)
                arcTo(10.5f, 10.5f, 0f, false, true, 14f, 3.5f)
                close()
                moveToRelative(9.1f, 11.17f)
                lineToRelative(-7.9f, 7.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(7.9f, -7.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _EmojiEdit28!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiEdit28: ImageVector? = null
