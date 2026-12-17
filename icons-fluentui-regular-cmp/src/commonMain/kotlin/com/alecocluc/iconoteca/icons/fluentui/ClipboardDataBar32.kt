package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClipboardDataBar32: ImageVector
    get() {
        if (_ClipboardDataBar32 != null) {
            return _ClipboardDataBar32!!
        }
        _ClipboardDataBar32 = ImageVector.Builder(
            name = "ClipboardDataBar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 12f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveToRelative(4f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(7f, 2.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(19f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
                horizontalLineToRelative(1.67f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, true, 13f, 2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-6f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(8.5f, 6f)
                curveTo(7.67f, 6f, 7f, 6.67f, 7f, 7.5f)
                verticalLineToRelative(19f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-19f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1.67f)
                arcTo(3f, 3f, 0f, false, true, 19f, 8f)
                horizontalLineToRelative(-6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.83f, -2f)
                horizontalLineTo(8.5f)
                close()
            }
        }.build()
        return _ClipboardDataBar32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardDataBar32: ImageVector? = null
