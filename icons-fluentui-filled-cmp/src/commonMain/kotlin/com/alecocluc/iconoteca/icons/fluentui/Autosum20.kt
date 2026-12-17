package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Autosum20: ImageVector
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
                moveTo(3.81f, 3.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.69f, -0.45f)
                horizontalLineToRelative(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(6.26f)
                lineToRelative(4.15f, 4.3f)
                curveToRelative(0.26f, 0.28f, 0.28f, 0.72f, 0.03f, 1f)
                lineToRelative(-4.34f, 5.2f)
                horizontalLineToRelative(9.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.58f, -1.23f)
                lineToRelative(4.94f, -5.9f)
                lineToRelative(-4.9f, -5.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.15f, -0.81f)
                close()
            }
        }.build()
        return _Autosum20!!
    }

@Suppress("ObjectPropertyName")
private var _Autosum20: ImageVector? = null
