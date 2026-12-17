package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Alert24: ImageVector
    get() {
        if (_Alert24 != null) {
            return _Alert24!!
        }
        _Alert24 = ImageVector.Builder(
            name = "Alert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.04f, 19f)
                horizontalLineToRelative(5.92f)
                arcToRelative(3f, 3f, 0f, false, true, -5.92f, 0f)
                close()
                moveTo(12f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                verticalLineToRelative(4f)
                lineToRelative(1.42f, 3.16f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.87f, 1.34f)
                horizontalLineTo(3.95f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, -0.86f, -1.34f)
                lineTo(4.5f, 13.5f)
                verticalLineTo(9.24f)
                arcTo(7.5f, 7.5f, 0f, false, true, 12f, 2f)
                close()
            }
        }.build()
        return _Alert24!!
    }

@Suppress("ObjectPropertyName")
private var _Alert24: ImageVector? = null
