package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CaretRight20: ImageVector
    get() {
        if (_CaretRight20 != null) {
            return _CaretRight20!!
        }
        _CaretRight20 = ImageVector.Builder(
            name = "CaretRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 14.2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.63f, 0.78f)
                lineToRelative(4.72f, -3.81f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.34f)
                lineTo(8.63f, 5.02f)
                arcTo(1f, 1f, 0f, false, false, 7f, 5.8f)
                verticalLineToRelative(8.4f)
                close()
            }
        }.build()
        return _CaretRight20!!
    }

@Suppress("ObjectPropertyName")
private var _CaretRight20: ImageVector? = null
