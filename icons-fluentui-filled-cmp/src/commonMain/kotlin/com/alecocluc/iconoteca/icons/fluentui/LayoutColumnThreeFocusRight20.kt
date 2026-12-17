package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnThreeFocusRight20: ImageVector
    get() {
        if (_LayoutColumnThreeFocusRight20 != null) {
            return _LayoutColumnThreeFocusRight20!!
        }
        _LayoutColumnThreeFocusRight20 = ImageVector.Builder(
            name = "LayoutColumnThreeFocusRight20",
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
                moveTo(8f, 16f)
                verticalLineTo(4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(12f)
                horizontalLineTo(8f)
                close()
                moveToRelative(-1f, 0f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _LayoutColumnThreeFocusRight20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnThreeFocusRight20: ImageVector? = null
