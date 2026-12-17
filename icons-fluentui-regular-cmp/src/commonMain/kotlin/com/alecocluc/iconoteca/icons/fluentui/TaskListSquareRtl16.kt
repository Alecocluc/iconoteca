package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TaskListSquareRtl16: ImageVector
    get() {
        if (_TaskListSquareRtl16 != null) {
            return _TaskListSquareRtl16!!
        }
        _TaskListSquareRtl16 = ImageVector.Builder(
            name = "TaskListSquareRtl16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(-0.25f, 7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.75f)
                close()
                moveToRelative(6.85f, 3.15f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-0.75f, -0.74f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.71f)
                lineToRelative(0.4f, 0.4f)
                lineToRelative(1.14f, -1.15f)
                curveToRelative(0.2f, -0.2f, 0.52f, -0.2f, 0.71f, 0f)
                close()
                moveToRelative(0f, -3.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(9.74f, 6.29f)
                lineToRelative(-0.4f, -0.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.72f)
                lineToRelative(0.74f, 0.74f)
                curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0f)
                lineToRelative(1.5f, -1.5f)
                close()
            }
        }.build()
        return _TaskListSquareRtl16!!
    }

@Suppress("ObjectPropertyName")
private var _TaskListSquareRtl16: ImageVector? = null
