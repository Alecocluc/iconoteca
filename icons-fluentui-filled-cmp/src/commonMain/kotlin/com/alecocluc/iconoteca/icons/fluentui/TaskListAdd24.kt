package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TaskListAdd24: ImageVector
    get() {
        if (_TaskListAdd24 != null) {
            return _TaskListAdd24!!
        }
        _TaskListAdd24 = ImageVector.Builder(
            name = "TaskListAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(4f, 3.58f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(11f, 17.5f)
                curveToRelative(0f, 0.17f, 0f, 0.33f, 0.02f, 0.5f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(11.18f)
                curveToRelative(-0.12f, 0.48f, -0.18f, 0.98f, -0.18f, 1.5f)
                close()
                moveToRelative(6.5f, -6.5f)
                curveToRelative(1.27f, 0f, 2.46f, 0.37f, 3.47f, 1f)
                horizontalLineToRelative(0.15f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                horizontalLineTo(9.88f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 2f)
                horizontalLineToRelative(4.03f)
                curveToRelative(1f, -0.63f, 2.2f, -1f, 3.47f, -1f)
                close()
                moveTo(21f, 4f)
                horizontalLineTo(9.88f)
                arcTo(1f, 1f, 0f, false, false, 10f, 6f)
                horizontalLineToRelative(11.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 4f)
                close()
                moveTo(6.7f, 15.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(4f, 16.58f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(5.3f, 8.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(0.3f, 0.29f)
                lineToRelative(1.3f, -1.3f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _TaskListAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _TaskListAdd24: ImageVector? = null
