package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Juejin: ImageVector
    get() {
        if (_Juejin != null) {
            return _Juejin!!
        }
        _Juejin = ImageVector.Builder(
            name = "Juejin",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 14.316f)
                lineToRelative(7.454f, -5.88f)
                lineToRelative(-2.022f, -1.625f)
                lineTo(12f, 11.1f)
                lineToRelative(-0.004f, 0.003f)
                lineToRelative(-5.432f, -4.288f)
                lineToRelative(-2.02f, 1.624f)
                lineToRelative(7.452f, 5.88f)
                close()
                moveToRelative(0f, -7.247f)
                lineToRelative(2.89f, -2.298f)
                lineTo(12f, 2.453f)
                lineToRelative(-0.004f, -0.005f)
                lineToRelative(-2.884f, 2.318f)
                lineToRelative(2.884f, 2.3f)
                close()
                moveToRelative(0f, 11.266f)
                lineToRelative(-0.005f, 0.002f)
                lineToRelative(-9.975f, -7.87f)
                lineTo(0f, 12.088f)
                lineToRelative(0.194f, 0.156f)
                lineToRelative(11.803f, 9.308f)
                lineToRelative(7.463f, -5.885f)
                lineTo(24f, 12.085f)
                lineToRelative(-2.023f, -1.624f)
                close()
            }
        }.build()
        return _Juejin!!
    }

@Suppress("ObjectPropertyName")
private var _Juejin: ImageVector? = null
