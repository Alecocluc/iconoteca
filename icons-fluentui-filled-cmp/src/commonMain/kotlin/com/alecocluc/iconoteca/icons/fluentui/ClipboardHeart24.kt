package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardHeart24: ImageVector
    get() {
        if (_ClipboardHeart24 != null) {
            return _ClipboardHeart24!!
        }
        _ClipboardHeart24 = ImageVector.Builder(
            name = "ClipboardHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(4.98f)
                arcToRelative(4.46f, 4.46f, 0f, false, false, -2.99f, 0.73f)
                arcToRelative(4.47f, 4.47f, 0f, false, false, -5.64f, 6.87f)
                lineTo(14.54f, 22f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                close()
                moveToRelative(3.5f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(3.26f, 19.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.53f, -0.22f)
                lineToRelative(-4.4f, -4.4f)
                arcToRelative(3.47f, 3.47f, 0f, true, true, 4.9f, -4.91f)
                lineToRelative(0.03f, 0.04f)
                lineToRelative(0.04f, -0.04f)
                arcToRelative(3.47f, 3.47f, 0f, true, true, 4.9f, 4.9f)
                lineToRelative(-4.4f, 4.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.54f, 0.22f)
                close()
            }
        }.build()
        return _ClipboardHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardHeart24: ImageVector? = null
