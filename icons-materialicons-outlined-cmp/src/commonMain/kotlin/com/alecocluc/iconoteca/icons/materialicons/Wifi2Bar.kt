package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Wifi2Bar: ImageVector
    get() {
        if (_Wifi2Bar != null) {
            return _Wifi2Bar!!
        }
        _Wifi2Bar = ImageVector.Builder(
            name = "Wifi2Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 10f)
                curveToRelative(3.03f, 0f, 5.78f, 1.23f, 7.76f, 3.22f)
                lineToRelative(-2.12f, 2.12f)
                arcTo(7.967f, 7.967f, 0f, false, false, 12f, 13f)
                curveToRelative(-2.2f, 0f, -4.2f, 0.9f, -5.64f, 2.35f)
                lineToRelative(-2.12f, -2.12f)
                curveTo(6.22f, 11.23f, 8.97f, 10f, 12f, 10f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-1.38f, 0f, -2.63f, 0.56f, -3.53f, 1.46f)
                lineTo(12f, 21f)
                lineToRelative(3.53f, -3.54f)
                arcTo(4.98f, 4.98f, 0f, false, false, 12f, 16f)
                close()
            }
        }.build()
        return _Wifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi2Bar: ImageVector? = null
