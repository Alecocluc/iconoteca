package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardPaste32: ImageVector
    get() {
        if (_ClipboardPaste32 != null) {
            return _ClipboardPaste32!!
        }
        _ClipboardPaste32 = ImageVector.Builder(
            name = "ClipboardPaste32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.17f, 6f)
                horizontalLineTo(7.5f)
                curveTo(6.67f, 6f, 6f, 6.67f, 6f, 7.5f)
                verticalLineToRelative(19f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4f, 26.5f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 4f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
                horizontalLineToRelative(1.67f)
                arcTo(3.5f, 3.5f, 0f, false, true, 26f, 7.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.67f)
                arcTo(3f, 3f, 0f, false, true, 18f, 8f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.83f, -2f)
                close()
                moveTo(11f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(3f, 8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, -3.5f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.5f, 3.5f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, -3.5f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _ClipboardPaste32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardPaste32: ImageVector? = null
