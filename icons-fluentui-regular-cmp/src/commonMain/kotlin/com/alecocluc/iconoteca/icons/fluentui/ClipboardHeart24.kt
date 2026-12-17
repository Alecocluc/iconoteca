package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardHeart24: ImageVector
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
                moveTo(20f, 6.25f)
                verticalLineToRelative(4.98f)
                curveToRelative(-0.5f, -0.05f, -1f, -0.03f, -1.5f, 0.09f)
                verticalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(-0.4f, 0.6f, -1.09f, 1f, -1.87f, 1f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.78f, 0f, -1.47f, -0.4f, -1.87f, -1f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(6.79f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(6.25f)
                curveTo(4f, 5.01f, 5f, 4f, 6.25f, 4f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.13f, -1.13f, 1.08f, -2f, 2.24f, -2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.16f, 0f, 2.11f, 0.87f, 2.24f, 2f)
                horizontalLineToRelative(1.76f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                close()
                moveTo(16f, 4.1f)
                verticalLineToRelative(0.15f)
                verticalLineToRelative(-0.15f)
                close()
                moveToRelative(-5.75f, -0.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(6.23f, 19.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(4.41f, -4.4f)
                arcToRelative(3.47f, 3.47f, 0f, true, false, -4.9f, -4.91f)
                lineToRelative(-0.04f, 0.04f)
                lineToRelative(-0.03f, -0.04f)
                arcToRelative(3.47f, 3.47f, 0f, true, false, -4.9f, 4.9f)
                lineToRelative(4.4f, 4.41f)
                close()
            }
        }.build()
        return _ClipboardHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardHeart24: ImageVector? = null
