package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Thinking24: ImageVector
    get() {
        if (_Thinking24 != null) {
            return _Thinking24!!
        }
        _Thinking24 = ImageVector.Builder(
            name = "Thinking24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 18f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveTo(9.5f, 15f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveTo(11.82f, 2f)
                arcToRelative(5.41f, 5.41f, 0f, false, true, 5.33f, 4.47f)
                horizontalLineToRelative(0.09f)
                arcToRelative(3.76f, 3.76f, 0f, true, true, 0f, 7.53f)
                horizontalLineTo(6.4f)
                arcToRelative(3.76f, 3.76f, 0f, true, true, 0f, -7.53f)
                horizontalLineToRelative(0.08f)
                arcTo(5.41f, 5.41f, 0f, false, true, 11.82f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -3.91f, 3.73f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.7f, 0.65f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(2.31f, 2.31f, 0f, true, false, 0f, 4.62f)
                horizontalLineToRelative(10.63f)
                arcToRelative(2.31f, 2.31f, 0f, true, false, 0f, -4.62f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.69f, -0.65f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, -3.92f, -3.73f)
                close()
            }
        }.build()
        return _Thinking24!!
    }

@Suppress("ObjectPropertyName")
private var _Thinking24: ImageVector? = null
