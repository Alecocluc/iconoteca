package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SmartwatchDot20: ImageVector
    get() {
        if (_SmartwatchDot20 != null) {
            return _SmartwatchDot20!!
        }
        _SmartwatchDot20 = ImageVector.Builder(
            name = "SmartwatchDot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 2f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(-3f, 0.68f)
                arcTo(2f, 2f, 0f, false, false, 12f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1.27f)
                arcTo(2f, 2f, 0f, false, false, 5f, 7f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 1f, 1.73f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1.27f)
                arcTo(2f, 2f, 0f, false, false, 15f, 13f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineToRelative(-0.34f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1f, -0.71f)
                arcTo(1f, 1f, 0f, false, true, 14f, 7f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 0.37f, 0.07f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 0.14f, -3.39f)
                close()
                moveTo(13f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.5f)
                close()
                moveTo(7f, 15f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _SmartwatchDot20!!
    }

@Suppress("ObjectPropertyName")
private var _SmartwatchDot20: ImageVector? = null
