package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TaskListRtl24: ImageVector
    get() {
        if (_TaskListRtl24 != null) {
            return _TaskListRtl24!!
        }
        _TaskListRtl24 = ImageVector.Builder(
            name = "TaskListRtl24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(19f, 4.58f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.42f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveTo(14f, 17f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 19f)
                horizontalLineToRelative(11.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 13f)
                horizontalLineToRelative(11.12f)
                arcToRelative(1f, 1f, 0f, false, false, -0.12f, -2f)
                close()
                moveToRelative(0f, -6f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 7f)
                horizontalLineToRelative(11.12f)
                arcTo(1f, 1f, 0f, false, false, 14f, 5f)
                close()
                moveToRelative(7.7f, 11.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(19f, 17.58f)
                lineToRelative(-0.3f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
                moveToRelative(-1.4f, -6.5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.4f, 1.4f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                lineToRelative(-1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(0.3f, 0.29f)
                lineToRelative(1.3f, -1.3f)
                close()
            }
        }.build()
        return _TaskListRtl24!!
    }

@Suppress("ObjectPropertyName")
private var _TaskListRtl24: ImageVector? = null
