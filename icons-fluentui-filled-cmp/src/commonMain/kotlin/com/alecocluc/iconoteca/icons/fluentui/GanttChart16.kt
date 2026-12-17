package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GanttChart16: ImageVector
    get() {
        if (_GanttChart16 != null) {
            return _GanttChart16!!
        }
        _GanttChart16 = ImageVector.Builder(
            name = "GanttChart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.41f, 2f)
                horizontalLineTo(10f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 10f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.4f, -2.95f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 6f)
                horizontalLineTo(11f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(11f)
                close()
                moveTo(9f, 9.5f)
                curveToRelative(0f, -0.18f, 0.03f, -0.34f, 0.09f, -0.5f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 7.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2.09f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                close()
                moveTo(5f, 7f)
                horizontalLineTo(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                horizontalLineTo(5f)
                verticalLineTo(3f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineTo(5f)
                verticalLineTo(7f)
                close()
                moveTo(3.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(4f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _GanttChart16!!
    }

@Suppress("ObjectPropertyName")
private var _GanttChart16: ImageVector? = null
