package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Autosum16: ImageVector
    get() {
        if (_Autosum16 != null) {
            return _Autosum16!!
        }
        _Autosum16 = ImageVector.Builder(
            name = "Autosum16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.54f, 2.3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(4.17f)
                lineToRelative(4.08f, 4.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.02f, 0.67f)
                lineTo(4.07f, 13f)
                horizontalLineToRelative(8.43f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.39f, -0.82f)
                lineToRelative(4.6f, -5.56f)
                lineToRelative(-4.57f, -4.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.55f)
                close()
            }
        }.build()
        return _Autosum16!!
    }

@Suppress("ObjectPropertyName")
private var _Autosum16: ImageVector? = null
