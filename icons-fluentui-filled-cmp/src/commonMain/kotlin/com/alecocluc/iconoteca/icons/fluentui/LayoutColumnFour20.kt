package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFour20: ImageVector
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
                moveTo(14f, 17f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                verticalLineToRelative(14f)
                close()
                moveTo(13f, 3f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(13f)
                verticalLineTo(3f)
                close()
                moveTo(7f, 3f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                close()
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutColumnFour20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFour20: ImageVector? = null
