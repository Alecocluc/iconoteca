package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretRight16: ImageVector
    get() {
        if (_CaretRight16 != null) {
            return _CaretRight16!!
        }
        _CaretRight16 = ImageVector.Builder(
            name = "CaretRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.57f, 11.84f)
                arcTo(1f, 1f, 0f, false, true, 6f, 11.02f)
                verticalLineTo(4.98f)
                arcToRelative(1f, 1f, 0f, false, true, 1.57f, -0.82f)
                lineToRelative(3.79f, 2.62f)
                curveToRelative(0.85f, 0.59f, 0.85f, 1.85f, 0f, 2.44f)
                lineToRelative(-3.79f, 2.62f)
                close()
                moveTo(7f, 11.02f)
                lineToRelative(3.78f, -2.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.82f)
                lineTo(7f, 4.98f)
                verticalLineToRelative(6.04f)
                close()
            }
        }.build()
        return _CaretRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CaretRight16: ImageVector? = null
