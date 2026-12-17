package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Class20: ImageVector
    get() {
        if (_Class20 != null) {
            return _Class20!!
        }
        _Class20 = ImageVector.Builder(
            name = "Class20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(8.5f, 7.62f)
                lineTo(6.8f, 8.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineTo(2f)
                close()
                moveToRelative(4f, 0f)
                horizontalLineTo(7f)
                verticalLineToRelative(5.5f)
                lineToRelative(1.2f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0f)
                lineToRelative(1.2f, 0.9f)
                verticalLineTo(2f)
                close()
            }
        }.build()
        return _Class20!!
    }

@Suppress("ObjectPropertyName")
private var _Class20: ImageVector? = null
