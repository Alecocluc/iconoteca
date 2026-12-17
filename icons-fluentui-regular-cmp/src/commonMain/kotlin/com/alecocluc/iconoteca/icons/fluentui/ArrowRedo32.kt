package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRedo32: ImageVector
    get() {
        if (_ArrowRedo32 != null) {
            return _ArrowRedo32!!
        }
        _ArrowRedo32 = ImageVector.Builder(
            name = "ArrowRedo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.63f, 7.04f)
                arcToRelative(5.9f, 5.9f, 0f, false, true, 4.61f, -2.1f)
                arcToRelative(7f, 7f, 0f, false, true, 5f, 2.57f)
                lineTo(23.62f, 14f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8.54f)
                lineTo(19.76f, 6.2f)
                lineToRelative(-0.01f, -0.01f)
                arcToRelative(9f, 9f, 0f, false, false, -6.45f, -3.25f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, -6.17f, 2.77f)
                arcToRelative(8.42f, 8.42f, 0f, false, false, 0.01f, 11.2f)
                lineToRelative(5.59f, 5.83f)
                lineToRelative(5.43f, 5.63f)
                lineToRelative(0.32f, 0.32f)
                arcToRelative(1f, 1f, 0f, false, false, 1.43f, -1.4f)
                lineToRelative(-0.31f, -0.31f)
                lineToRelative(-5.43f, -5.62f)
                lineToRelative(-5.56f, -5.82f)
                arcToRelative(6.42f, 6.42f, 0f, false, true, 0.02f, -8.5f)
                close()
            }
        }.build()
        return _ArrowRedo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo32: ImageVector? = null
