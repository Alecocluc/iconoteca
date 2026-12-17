package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRedo24: ImageVector
    get() {
        if (_ArrowRedo24 != null) {
            return _ArrowRedo24!!
        }
        _ArrowRedo24 = ImageVector.Builder(
            name = "ArrowRedo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 7.59f)
                lineToRelative(-3.64f, -3.64f)
                arcToRelative(6.66f, 6.66f, 0f, true, false, -9.42f, 9.42f)
                lineToRelative(8.34f, 8.34f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, -1.42f)
                lineToRelative(-8.34f, -8.33f)
                arcToRelative(4.66f, 4.66f, 0f, false, true, 6.42f, -6.76f)
                lineToRelative(0.18f, 0.17f)
                lineTo(16.59f, 9f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, 1f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.88f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, -0.11f)
                verticalLineToRelative(4.7f)
                lineToRelative(-3.64f, -3.64f)
                lineTo(18f, 7.6f)
                close()
            }
        }.build()
        return _ArrowRedo24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo24: ImageVector? = null
