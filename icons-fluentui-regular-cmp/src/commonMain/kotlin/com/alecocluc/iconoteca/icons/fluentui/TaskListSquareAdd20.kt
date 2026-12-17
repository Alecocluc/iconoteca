package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TaskListSquareAdd20: ImageVector
    get() {
        if (_TaskListSquareAdd20 != null) {
            return _TaskListSquareAdd20!!
        }
        _TaskListSquareAdd20 = ImageVector.Builder(
            name = "TaskListSquareAdd20",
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
                horizontalLineToRelative(3.6f)
                curveToRelative(-0.16f, -0.32f, -0.3f, -0.65f, -0.4f, -1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.24f, 1f, 0.4f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(3.35f, 4.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7.23f, 7.8f)
                lineToRelative(-0.4f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, 0.73f)
                lineToRelative(0.75f, 0.69f)
                curveToRelative(0.2f, 0.18f, 0.5f, 0.17f, 0.7f, -0.02f)
                lineTo(9.34f, 7.1f)
                close()
                moveToRelative(0f, 4.3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(7.6f, 13.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.69f, 0.02f)
                lineToRelative(-0.75f, -0.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, -0.73f)
                lineToRelative(0.4f, 0.36f)
                lineToRelative(1.4f, -1.41f)
                curveToRelative(0.2f, -0.2f, 0.52f, -0.2f, 0.71f, 0f)
                close()
                moveToRelative(1.15f, -3.9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(8.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _TaskListSquareAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _TaskListSquareAdd20: ImageVector? = null
