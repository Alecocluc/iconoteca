package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Openvpn: ImageVector
    get() {
        if (_Openvpn != null) {
            return _Openvpn!!
        }
        _Openvpn = ImageVector.Builder(
            name = "Openvpn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0.357f)
                curveTo(5.385f, 0.357f, 0f, 5.69f, 0f, 12.254f)
                curveToRelative(0f, 4.36f, 2.358f, 8.153f, 5.896f, 10.204f)
                lineToRelative(0.77f, -5.076f)
                arcToRelative(7.046f, 7.046f, 0f, false, true, -1.846f, -4.719f)
                curveToRelative(0f, -3.897f, 3.18f, -7.076f, 7.13f, -7.076f)
                curveToRelative(3.948f, 0f, 7.126f, 3.18f, 7.126f, 7.076f)
                curveToRelative(0f, 1.847f, -0.717f, 3.488f, -1.846f, 4.77f)
                lineTo(18f, 22.51f)
                curveToRelative(3.59f, -2.05f, 6f, -5.899f, 6f, -10.258f)
                curveTo(24f, 5.69f, 18.615f, 0.357f, 12f, 0.357f)
                close()
                moveToRelative(-0.05f, 8.157f)
                arcToRelative(3.786f, 3.786f, 0f, false, false, -3.796f, 3.795f)
                arcToRelative(3.738f, 3.738f, 0f, false, false, 2.461f, 3.54f)
                lineTo(9.13f, 23.643f)
                horizontalLineToRelative(5.64f)
                lineToRelative(-1.435f, -7.795f)
                curveToRelative(1.385f, -0.564f, 2.41f, -1.898f, 2.41f, -3.54f)
                arcToRelative(3.786f, 3.786f, 0f, false, false, -3.795f, -3.794f)
                close()
            }
        }.build()
        return _Openvpn!!
    }

@Suppress("ObjectPropertyName")
private var _Openvpn: ImageVector? = null
