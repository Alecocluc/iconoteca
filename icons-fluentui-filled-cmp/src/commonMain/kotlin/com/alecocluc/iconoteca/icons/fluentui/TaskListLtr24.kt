package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TaskListLtr24: ImageVector
    get() {
        if (_TaskListLtr24 != null) {
            return _TaskListLtr24!!
        }
        _TaskListLtr24 = ImageVector.Builder(
            name = "TaskListLtr24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.7f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(4f, 4.58f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(21f, 17f)
                horizontalLineTo(9.88f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 2f)
                horizontalLineToRelative(11f)
                lineToRelative(0.12f, -0.01f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineTo(9.88f)
                arcToRelative(1f, 1f, 0f, false, false, 0.12f, 2f)
                horizontalLineToRelative(11.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineTo(9.88f)
                arcTo(1f, 1f, 0f, false, false, 10f, 7f)
                horizontalLineToRelative(11.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 5f)
                close()
                moveTo(6.7f, 16.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(4f, 17.58f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(5.3f, 9.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, -1.4f)
                lineToRelative(0.3f, 0.29f)
                lineToRelative(1.3f, -1.3f)
                close()
            }
        }.build()
        return _TaskListLtr24!!
    }

@Suppress("ObjectPropertyName")
private var _TaskListLtr24: ImageVector? = null
