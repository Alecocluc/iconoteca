package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretLeft20: ImageVector
    get() {
        if (_CaretLeft20 != null) {
            return _CaretLeft20!!
        }
        _CaretLeft20 = ImageVector.Builder(
            name = "CaretLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.37f, 14.98f)
                arcTo(1f, 1f, 0f, false, false, 13f, 14.2f)
                verticalLineTo(5.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.63f, -0.78f)
                lineTo(6.65f, 8.83f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.34f)
                lineToRelative(4.72f, 3.81f)
                close()
                moveTo(12f, 5.8f)
                verticalLineToRelative(8.4f)
                lineTo(7.28f, 10.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.78f)
                lineTo(12f, 5.8f)
                close()
            }
        }.build()
        return _CaretLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft20: ImageVector? = null
