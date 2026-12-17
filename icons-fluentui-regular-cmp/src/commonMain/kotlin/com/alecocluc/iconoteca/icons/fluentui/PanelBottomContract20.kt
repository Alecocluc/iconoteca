package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelBottomContract20: ImageVector
    get() {
        if (_PanelBottomContract20 != null) {
            return _PanelBottomContract20!!
        }
        _PanelBottomContract20 = ImageVector.Builder(
            name = "PanelBottomContract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.5f, 11.17f)
                lineToRelative(0.87f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0.66f)
                lineToRelative(-1.75f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0f)
                lineToRelative(-1.75f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.76f, -0.65f)
                lineToRelative(0.87f, 1f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(3.67f)
                close()
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveTo(3f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-3.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.3f, 0.5f)
                lineToRelative(-0.44f, 0.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(4.57f)
                lineToRelative(-0.45f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.29f, -0.5f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _PanelBottomContract20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelBottomContract20: ImageVector? = null
