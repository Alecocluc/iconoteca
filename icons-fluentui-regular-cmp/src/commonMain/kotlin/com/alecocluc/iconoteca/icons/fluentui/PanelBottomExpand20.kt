package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PanelBottomExpand20: ImageVector
    get() {
        if (_PanelBottomExpand20 != null) {
            return _PanelBottomExpand20!!
        }
        _PanelBottomExpand20 = ImageVector.Builder(
            name = "PanelBottomExpand20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.5f, 8.83f)
                lineToRelative(0.87f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, -0.66f)
                lineToRelative(-1.75f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, 0f)
                lineToRelative(-1.75f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0.65f)
                lineToRelative(0.87f, -1f)
                verticalLineToRelative(3.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.83f)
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
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _PanelBottomExpand20!!
    }

@Suppress("ObjectPropertyName")
private var _PanelBottomExpand20: ImageVector? = null
