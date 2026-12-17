package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowLeft20: ImageVector
    get() {
        if (_ArrowLeft20 != null) {
            return _ArrowLeft20!!
        }
        _ArrowLeft20 = ImageVector.Builder(
            name = "ArrowLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.16f, 16.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.67f, -0.74f)
                lineTo(3.67f, 10.5f)
                horizontalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(3.67f)
                lineToRelative(6.16f, -5.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.67f, -0.74f)
                lineTo(2.24f, 9.44f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.11f)
                lineToRelative(6.92f, 6.32f)
                close()
            }
        }.build()
        return _ArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft20: ImageVector? = null
