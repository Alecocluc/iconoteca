package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Autosum24: ImageVector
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
                moveTo(5.06f, 4.46f)
                arcTo(0.75f, 0.75f, 0f, false, true, 5.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(7.52f)
                lineToRelative(5.36f, 5.54f)
                curveToRelative(0.27f, 0.28f, 0.28f, 0.71f, 0.03f, 1f)
                lineTo(7.38f, 18.5f)
                horizontalLineToRelative(10.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.57f, -1.24f)
                lineToRelative(6.15f, -7.17f)
                lineTo(5.2f, 5.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.15f, -0.81f)
                close()
            }
        }.build()
        return _Autosum24!!
    }

@Suppress("ObjectPropertyName")
private var _Autosum24: ImageVector? = null
