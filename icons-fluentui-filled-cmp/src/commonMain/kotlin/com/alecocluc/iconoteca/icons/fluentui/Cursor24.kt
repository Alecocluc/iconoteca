package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Cursor24: ImageVector
    get() {
        if (_Cursor24 != null) {
            return _Cursor24!!
        }
        _Cursor24 = ImageVector.Builder(
            name = "Cursor24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.92f, 2.3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5.5f, 3.48f)
                verticalLineTo(20.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.68f, 0.93f)
                lineToRelative(4.19f, -5.3f)
                curveToRelative(0.31f, -0.4f, 0.79f, -0.62f, 1.3f, -0.62f)
                horizontalLineToRelative(6.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.93f, -2.69f)
                lineTo(7.92f, 2.3f)
                close()
            }
        }.build()
        return _Cursor24!!
    }

@Suppress("ObjectPropertyName")
private var _Cursor24: ImageVector? = null
