package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EmojiLaugh24: ImageVector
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
                moveTo(6.75f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.82f)
                curveToRelative(0.28f, 3.07f, 2.55f, 5.68f, 6f, 5.68f)
                reflectiveCurveToRelative(5.72f, -2.6f, 6f, -5.68f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.82f)
                horizontalLineTo(6.75f)
                close()
                moveTo(12f, 17f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, -4.37f, -3.5f)
                horizontalLineToRelative(8.74f)
                arcTo(4.4f, 4.4f, 0f, false, true, 12f, 17f)
                close()
                moveToRelative(3.25f, -8.25f)
                curveToRelative(-0.4f, 0f, -0.71f, 0.29f, -0.76f, 0.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.48f, -0.22f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.24f, -1.89f)
                curveToRelative(1.12f, 0f, 2.08f, 0.8f, 2.24f, 1.89f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.48f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.76f, -0.61f)
                close()
                moveToRelative(-7.26f, 0.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.76f, -0.61f)
                curveToRelative(0.4f, 0f, 0.71f, 0.29f, 0.76f, 0.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.48f, -0.22f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.24f, -1.89f)
                curveToRelative(-1.12f, 0f, -2.08f, 0.8f, -2.24f, 1.89f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.48f, 0.22f)
                close()
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, true, -17f, 0f)
                close()
            }
        }.build()
        return _EmojiLaugh24!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiLaugh24: ImageVector? = null
