package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardTextLtr32: ImageVector
    get() {
        if (_ClipboardTextLtr32 != null) {
            return _ClipboardTextLtr32!!
        }
        _ClipboardTextLtr32 = ImageVector.Builder(
            name = "ClipboardTextLtr32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-8f)
                close()
                moveTo(21.83f, 4f)
                arcTo(3f, 3f, 0f, false, false, 19f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, false, -2.83f, 2f)
                horizontalLineTo(8.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(19f)
                arcTo(3.5f, 3.5f, 0f, false, false, 8.5f, 30f)
                horizontalLineToRelative(15f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, false, 23.5f, 4f)
                horizontalLineToRelative(-1.67f)
                close()
                moveTo(12f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(7f, 7.5f)
                curveTo(7f, 6.67f, 7.67f, 6f, 8.5f, 6f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, false, 13f, 8f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 2.83f, -2f)
                horizontalLineToRelative(1.67f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(19f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 26.5f)
                verticalLineToRelative(-19f)
                close()
            }
        }.build()
        return _ClipboardTextLtr32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTextLtr32: ImageVector? = null
