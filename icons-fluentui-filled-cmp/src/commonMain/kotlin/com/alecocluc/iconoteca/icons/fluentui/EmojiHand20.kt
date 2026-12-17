package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiHand20: ImageVector
    get() {
        if (_EmojiHand20 != null) {
            return _EmojiHand20!!
        }
        _EmojiHand20 = ImageVector.Builder(
            name = "EmojiHand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4.25f)
                lineToRelative(0.31f, -0.06f)
                curveToRelative(0.32f, -0.04f, 0.7f, -0.02f, 1.07f, 0.14f)
                curveToRelative(0.38f, 0.16f, 0.74f, 0.44f, 1.04f, 0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.22f, 0.73f)
                arcToRelative(5.26f, 5.26f, 0f, false, false, -2.71f, 2.37f)
                curveTo(6.94f, 11.86f, 5.89f, 13f, 4.5f, 13f)
                horizontalLineToRelative(-0.26f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.62f)
                lineToRelative(-0.63f, -1.26f)
                arcTo(3.5f, 3.5f, 0f, false, true, 1f, 8.79f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(2.87f, 10.3f)
                curveToRelative(-0.28f, 0.54f, -0.74f, 1.18f, -1.35f, 1.7f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 4.21f, -5.85f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.66f, 2.2f)
                arcToRelative(4.27f, 4.27f, 0f, false, false, -2.22f, 1.92f)
                close()
                moveToRelative(2.38f, 1.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveToRelative(4.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-4.05f, 2.53f)
                curveToRelative(0.08f, 0.17f, 0.55f, 0.72f, 1.55f, 0.72f)
                reflectiveCurveToRelative(1.47f, -0.55f, 1.55f, -0.72f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.9f, 0.44f)
                curveToRelative(-0.25f, 0.5f, -1.05f, 1.28f, -2.45f, 1.28f)
                curveToRelative(-1.4f, 0f, -2.2f, -0.78f, -2.45f, -1.28f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.9f, -0.44f)
                close()
            }
        }.build()
        return _EmojiHand20!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiHand20: ImageVector? = null
