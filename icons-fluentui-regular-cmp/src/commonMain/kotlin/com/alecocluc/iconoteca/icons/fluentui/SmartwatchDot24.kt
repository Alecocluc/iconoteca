package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SmartwatchDot24: ImageVector
    get() {
        if (_SmartwatchDot24 != null) {
            return _SmartwatchDot24!!
        }
        _SmartwatchDot24 = ImageVector.Builder(
            name = "SmartwatchDot24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 1.79f, 1.1f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, 0.21f, 3.2f)
                verticalLineToRelative(0.1f)
                lineToRelative(0.1f, 0.06f)
                curveToRelative(0.25f, 0.37f, 0.57f, 0.69f, 0.94f, 0.94f)
                curveToRelative(0.29f, 0.46f, 0.46f, 1.01f, 0.46f, 1.6f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, true, -1.5f, 2.6f)
                verticalLineTo(20f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-2.4f)
                arcTo(3f, 3f, 0f, false, true, 6f, 15f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 1.5f, -2.6f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 1.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                verticalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(7f, 11.5f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                close()
                moveTo(9f, 20f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                close()
                moveTo(22f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _SmartwatchDot24!!
    }

@Suppress("ObjectPropertyName")
private var _SmartwatchDot24: ImageVector? = null
