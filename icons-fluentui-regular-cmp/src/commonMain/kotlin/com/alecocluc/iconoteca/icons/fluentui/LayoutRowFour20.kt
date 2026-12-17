package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayoutRowFour20: ImageVector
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
                moveTo(17f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(-3f, -2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                close()
                moveTo(4f, 10.5f)
                horizontalLineToRelative(12f)
                verticalLineTo(13f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2.5f)
                close()
                moveToRelative(0f, -1f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(4f)
                close()
                moveTo(6f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _LayoutRowFour20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFour20: ImageVector? = null
