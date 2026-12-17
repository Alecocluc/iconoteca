package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRedo32: ImageVector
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
                moveTo(27f, 4.26f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(6.18f)
                lineToRelative(-4.6f, -4.8f)
                arcToRelative(8.92f, 8.92f, 0f, false, false, -5.48f, -2.54f)
                arcTo(8.44f, 8.44f, 0f, false, false, 7.5f, 5.62f)
                arcTo(8.3f, 8.3f, 0f, false, false, 5f, 12.45f)
                arcToRelative(8.47f, 8.47f, 0f, false, false, 2.11f, 4.93f)
                lineToRelative(11.21f, 11.3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 1.78f, -1.76f)
                lineTo(8.89f, 15.62f)
                arcToRelative(6.04f, 6.04f, 0f, false, true, -1.4f, -3.41f)
                arcToRelative(5.8f, 5.8f, 0f, false, true, 1.77f, -4.83f)
                arcToRelative(5.95f, 5.95f, 0f, false, true, 4.92f, -1.8f)
                curveToRelative(1.67f, 0.17f, 3.13f, 0.95f, 3.91f, 1.78f)
                lineToRelative(4.95f, 5.16f)
                horizontalLineTo(16.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                horizontalLineToRelative(9.15f)
                curveToRelative(0.7f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(4.26f)
                close()
            }
        }.build()
        return _ArrowRedo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRedo32: ImageVector? = null
