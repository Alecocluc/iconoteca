package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelRightContract20: ImageVector
    get() {
        if (_PanelRightContract20 != null) {
            return _PanelRightContract20!!
        }
        _PanelRightContract20 = ImageVector.Builder(
            name = "PanelRightContract20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.18f, 10.5f)
                lineToRelative(-1f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.66f, 0.76f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.76f)
                lineToRelative(-2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.66f, 0.76f)
                lineToRelative(1f, 0.87f)
                horizontalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.68f)
                close()
                moveTo(16f, 16f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(-5f, -9f)
                verticalLineToRelative(10f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _PanelRightContract20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelRightContract20: ImageVector? = null
