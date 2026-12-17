package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackAdd20: ImageVector
    get() {
        if (_StackAdd20 != null) {
            return _StackAdd20!!
        }
        _StackAdd20 = ImageVector.Builder(
            name = "StackAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                verticalLineTo(4.5f)
                close()
                moveTo(5.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.9f, -8f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1.26f)
                arcTo(5.48f, 5.48f, 0f, false, false, 5.5f, 12f)
                close()
                moveToRelative(-1.23f, 3f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(12f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4.27f)
                close()
                moveToRelative(2f, 2f)
                curveToRelative(0.34f, 0.6f, 0.99f, 1f, 1.73f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -1f, -1.73f)
                verticalLineTo(12f)
                arcToRelative(5f, 5f, 0f, false, true, -5f, 5f)
                horizontalLineTo(6.27f)
                close()
            }
        }.build()
        return _StackAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _StackAdd20: ImageVector? = null
