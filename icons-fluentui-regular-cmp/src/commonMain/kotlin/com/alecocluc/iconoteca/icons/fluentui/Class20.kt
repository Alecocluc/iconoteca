package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Class20: ImageVector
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
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 1f, -1.73f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2f)
                verticalLineTo(2f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
                moveToRelative(2f, -2f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0.4f)
                lineToRelative(1.7f, -1.28f)
                lineToRelative(1.7f, 1.28f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, -0.4f)
                verticalLineTo(2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(1f, 5.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(4.5f)
                lineToRelative(-1.2f, -0.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0f)
                lineTo(7f, 7.5f)
                close()
            }
        }.build()
        return _Class20!!
    }

@Suppress("ObjectPropertyName")
private var _Class20: ImageVector? = null
