package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Autosum20: ImageVector
    get() {
        if (_Autosum20 != null) {
            return _Autosum20!!
        }
        _Autosum20 = ImageVector.Builder(
            name = "Autosum20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.04f, 3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.46f, -0.3f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(5.67f)
                lineToRelative(4.56f, 4.73f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.02f, 0.67f)
                lineToRelative(-4.68f, 5.6f)
                horizontalLineToRelative(9.93f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.38f, -0.82f)
                lineTo(9.2f, 9.6f)
                lineTo(4.14f, 4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.1f, -0.55f)
                close()
            }
        }.build()
        return _Autosum20!!
    }

@Suppress("ObjectPropertyName")
private var _Autosum20: ImageVector? = null
