package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TaskListSquareLtr48: ImageVector
    get() {
        if (_TaskListSquareLtr48 != null) {
            return _TaskListSquareLtr48!!
        }
        _TaskListSquareLtr48 = ImageVector.Builder(
            name = "TaskListSquareLtr48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 6f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                close()
                moveTo(21.63f, 26.62f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-3.37f, 3.36f)
                lineToRelative(-1.37f, -1.36f)
                lineToRelative(-0.1f, -0.09f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.66f, 1.85f)
                lineToRelative(2.25f, 2.25f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(4.25f, -4.25f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                close()
                moveToRelative(4.62f, 1.88f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-4.62f, -12.88f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-3.37f, 3.36f)
                lineToRelative(-1.37f, -1.36f)
                lineToRelative(-0.1f, -0.09f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.66f, 1.85f)
                lineToRelative(2.25f, 2.25f)
                curveToRelative(0.48f, 0.5f, 1.28f, 0.5f, 1.76f, 0f)
                lineToRelative(4.25f, -4.25f)
                curveToRelative(0.5f, -0.48f, 0.5f, -1.28f, 0f, -1.76f)
                close()
                moveTo(26.25f, 17f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _TaskListSquareLtr48!!
    }

@Suppress("ObjectPropertyName")
private var _TaskListSquareLtr48: ImageVector? = null
