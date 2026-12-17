package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardPaste32: ImageVector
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
                moveTo(7.5f, 6f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, false, 12f, 8f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 2.83f, -2f)
                horizontalLineToRelative(1.67f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, false, 22.5f, 4f)
                horizontalLineToRelative(-1.67f)
                arcTo(3f, 3f, 0f, false, false, 18f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.83f, 2f)
                horizontalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineToRelative(19f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 30f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 26.5f)
                verticalLineToRelative(-19f)
                curveTo(6f, 6.67f, 6.67f, 6f, 7.5f, 6f)
                close()
                moveTo(12f, 4f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(5.5f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-13f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(16f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-13f)
                close()
            }
        }.build()
        return _ClipboardPaste32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardPaste32: ImageVector? = null
