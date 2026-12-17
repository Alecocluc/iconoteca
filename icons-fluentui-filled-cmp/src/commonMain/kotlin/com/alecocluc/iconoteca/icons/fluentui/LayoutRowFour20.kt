package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFour20: ImageVector
    get() {
        if (_LayoutRowFour20 != null) {
            return _LayoutRowFour20!!
        }
        _LayoutRowFour20 = ImageVector.Builder(
            name = "LayoutRowFour20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                horizontalLineTo(3f)
                close()
                moveToRelative(14f, -1f)
                verticalLineToRelative(-2.5f)
                horizontalLineTo(3f)
                verticalLineTo(13f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(0f, -6f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                horizontalLineToRelative(14f)
                close()
            }
        }.build()
        return _LayoutRowFour20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFour20: ImageVector? = null
