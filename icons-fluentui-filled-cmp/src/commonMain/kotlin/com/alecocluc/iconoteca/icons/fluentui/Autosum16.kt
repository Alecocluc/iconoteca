package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autosum16: ImageVector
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
                moveTo(2.06f, 1.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.69f, -0.46f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.51f)
                lineToRelative(3.92f, 4.08f)
                curveToRelative(0.27f, 0.28f, 0.27f, 0.73f, 0f, 1.02f)
                lineToRelative(-3.99f, 4.4f)
                horizontalLineToRelative(7.81f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.56f, -1.25f)
                lineTo(6.86f, 7.6f)
                lineTo(2.2f, 2.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.15f, -0.81f)
                close()
            }
        }.build()
        return _Autosum16!!
    }

@Suppress("ObjectPropertyName")
private var _Autosum16: ImageVector? = null
