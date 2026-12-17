package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutColumnFour20: ImageVector
    get() {
        if (_LayoutColumnFour20 != null) {
            return _LayoutColumnFour20!!
        }
        _LayoutColumnFour20 = ImageVector.Builder(
            name = "LayoutColumnFour20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
                moveToRelative(6.5f, 10f)
                verticalLineTo(4f)
                horizontalLineTo(13f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(6.5f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _LayoutColumnFour20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFour20: ImageVector? = null
