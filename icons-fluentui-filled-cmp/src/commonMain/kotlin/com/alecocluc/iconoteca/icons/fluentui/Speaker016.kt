package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Speaker016: ImageVector
    get() {
        if (_Speaker016 != null) {
            return _Speaker016!!
        }
        _Speaker016 = ImageVector.Builder(
            name = "Speaker016",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.36f)
                lineTo(5.22f, 5f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 5f, 2f, 5.66f, 2f, 6.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.82f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.72f)
                lineToRelative(2.93f, 2.87f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 13.5f)
                verticalLineToRelative(-11f)
                close()
            }
        }.build()
        return _Speaker016!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker016: ImageVector? = null
