package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Adguard: ImageVector
    get() {
        if (_Adguard != null) {
            return _Adguard!!
        }
        _Adguard = ImageVector.Builder(
            name = "Adguard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(8.249f, 0f, 3.725f, 0.861f, 0f, 2.755f)
                curveTo(0f, 6.845f, -0.051f, 17.037f, 12f, 24f)
                curveTo(24.051f, 17.037f, 24f, 6.845f, 24f, 2.755f)
                curveTo(20.275f, 0.861f, 15.751f, 0f, 12f, 0f)
                close()
                moveToRelative(-0.106f, 15.429f)
                lineTo(6.857f, 9.612f)
                curveToRelative(0.331f, -0.239f, 1.75f, -1.143f, 2.794f, 0.042f)
                lineToRelative(2.187f, 2.588f)
                curveToRelative(0.009f, -0.001f, 5.801f, -5.948f, 5.815f, -5.938f)
                curveToRelative(0.246f, -0.22f, 0.694f, -0.503f, 1.204f, -0.101f)
                lineToRelative(-6.963f, 9.226f)
                close()
            }
        }.build()
        return _Adguard!!
    }

@Suppress("ObjectPropertyName")
private var _Adguard: ImageVector? = null
