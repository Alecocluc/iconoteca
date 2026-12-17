package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pulse24: ImageVector
    get() {
        if (_Pulse24 != null) {
            return _Pulse24!!
        }
        _Pulse24 = ImageVector.Builder(
            name = "Pulse24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.47f, 7.24f)
                lineToRelative(3.06f, 12.99f)
                curveToRelative(0.23f, 1f, 1.63f, 1.04f, 1.93f, 0.06f)
                lineToRelative(2.94f, -9.58f)
                lineToRelative(0.39f, 1.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0.97f, 0.76f)
                horizontalLineTo(21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-2.47f)
                lineToRelative(-1.06f, -4.24f)
                curveToRelative(-0.25f, -0.99f, -1.63f, -1.02f, -1.93f, -0.05f)
                lineToRelative(-2.91f, 9.47f)
                lineToRelative(-3.15f, -13.4f)
                curveToRelative(-0.24f, -1.03f, -1.7f, -1.04f, -1.95f, -0.02f)
                lineTo(5.47f, 11f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(3.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.97f, -0.76f)
                lineToRelative(1.25f, -5f)
                close()
            }
        }.build()
        return _Pulse24!!
    }

@Suppress("ObjectPropertyName")
private var _Pulse24: ImageVector? = null
