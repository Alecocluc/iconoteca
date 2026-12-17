package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.GanttChart24: ImageVector
    get() {
        if (_GanttChart24 != null) {
            return _GanttChart24!!
        }
        _GanttChart24 = ImageVector.Builder(
            name = "GanttChart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(2.25f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-3f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(9.25f, 20f)
                verticalLineToRelative(-9f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, false, 1.75f, 1.98f)
                verticalLineTo(20f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(12f, 10f)
                horizontalLineToRelative(2.75f)
                verticalLineTo(4f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(6f, 7f)
                horizontalLineToRelative(-2.25f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-9.5f)
                curveTo(22f, 5.45f, 20.54f, 4f, 18.75f, 4f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(6f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                close()
                moveTo(6f, 8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(5f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(4f, 2f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _GanttChart24!!
    }

@Suppress("ObjectPropertyName")
private var _GanttChart24: ImageVector? = null
