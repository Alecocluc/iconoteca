package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EmojiLaugh24: ImageVector
    get() {
        if (_EmojiLaugh24 != null) {
            return _EmojiLaugh24!!
        }
        _EmojiLaugh24 = ImageVector.Builder(
            name = "EmojiLaugh24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(2.5f, 7.36f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, -0.22f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.25f, -1.89f)
                curveToRelative(1.12f, 0f, 2.08f, 0.8f, 2.24f, 1.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.48f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.76f, -0.61f)
                curveToRelative(-0.4f, 0f, -0.71f, 0.29f, -0.76f, 0.61f)
                close()
                moveTo(12f, 18f)
                curveToRelative(-3.14f, 0f, -5.24f, -2.36f, -5.5f, -5.25f)
                horizontalLineToRelative(11f)
                curveTo(17.24f, 15.64f, 15.14f, 18f, 12f, 18f)
                close()
                moveTo(8.75f, 8.75f)
                curveToRelative(-0.4f, 0f, -0.71f, 0.29f, -0.76f, 0.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.48f, -0.22f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.24f, -1.89f)
                curveToRelative(1.12f, 0f, 2.08f, 0.8f, 2.24f, 1.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.48f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.76f, -0.61f)
                close()
            }
        }.build()
        return _EmojiLaugh24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiLaugh24: ImageVector? = null
