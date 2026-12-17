package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiHand16: ImageVector
    get() {
        if (_EmojiHand16 != null) {
            return _EmojiHand16!!
        }
        _EmojiHand16 = ImageVector.Builder(
            name = "EmojiHand16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.3f)
                curveToRelative(0f, 0.54f, 0.13f, 1.07f, 0.37f, 1.56f)
                lineTo(2f, 11.62f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.24f, 13f)
                horizontalLineToRelative(0.26f)
                curveToRelative(1.39f, 0f, 2.44f, -1.14f, 2.99f, -2.17f)
                curveToRelative(0.42f, -0.8f, 1.2f, -1.73f, 2.7f, -2.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, -0.74f)
                curveToRelative(-0.3f, -0.45f, -0.66f, -0.73f, -1.04f, -0.9f)
                arcTo(2.08f, 2.08f, 0f, false, false, 8f, 6.76f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveTo(11f, 16f)
                arcToRelative(5f, 5f, 0f, false, true, -4.42f, -2.66f)
                arcToRelative(5.74f, 5.74f, 0f, false, false, 1.8f, -2.05f)
                curveToRelative(0.31f, -0.6f, 0.93f, -1.36f, 2.21f, -1.91f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.66f, -2.21f)
                curveToRelative(-0.32f, -0.47f, -0.7f, -0.84f, -1.14f, -1.1f)
                arcTo(5f, 5f, 0f, true, true, 11f, 16f)
                close()
                moveToRelative(1.75f, -4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(-0.03f, 0.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0.23f)
                curveToRelative(-0.12f, 0.24f, -0.37f, 0.43f, -0.7f, 0.55f)
                curveToRelative(-0.32f, 0.13f, -0.65f, 0.17f, -0.85f, 0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                curveToRelative(0.3f, 0f, 0.77f, -0.06f, 1.22f, -0.23f)
                curveToRelative(0.45f, -0.18f, 0.95f, -0.5f, 1.23f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, -0.67f)
                close()
            }
        }.build()
        return _EmojiHand16!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiHand16: ImageVector? = null
