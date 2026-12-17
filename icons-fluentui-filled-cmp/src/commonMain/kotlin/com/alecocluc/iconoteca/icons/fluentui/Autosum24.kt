package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autosum24: ImageVector
    get() {
        if (_Autosum24 != null) {
            return _Autosum24!!
        }
        _Autosum24 = ImageVector.Builder(
            name = "Autosum24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.83f, 4.61f)
                arcTo(1f, 1f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8.11f)
                lineToRelative(4.95f, 5.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.04f, 1.34f)
                lineTo(7.92f, 18.5f)
                horizontalLineToRelative(10.33f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5.75f)
                arcToRelative(1f, 1f, 0f, false, true, -0.76f, -1.65f)
                lineToRelative(6f, -7f)
                lineTo(5.03f, 5.7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.2f, -1.09f)
                close()
            }
        }.build()
        return _Autosum24!!
    }

@Suppress("ObjectPropertyName")
private var _Autosum24: ImageVector? = null
