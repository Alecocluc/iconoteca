package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowRedo16: ImageVector
    get() {
        if (_ArrowRedo16 != null) {
            return _ArrowRedo16!!
        }
        _ArrowRedo16 = ImageVector.Builder(
            name = "ArrowRedo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3.84f)
                lineTo(8.83f, 3.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(5.03f, 5.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(3.88f, 8.12f)
                arcToRelative(3f, 3f, 0f, false, true, 4.24f, -4.24f)
                lineTo(11.24f, 7f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.9f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, 0.6f, -0.6f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowRedo16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo16: ImageVector? = null
