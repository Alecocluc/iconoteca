package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ifood: ImageVector
    get() {
        if (_Ifood != null) {
            return _Ifood!!
        }
        _Ifood = ImageVector.Builder(
            name = "Ifood",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.428f, 1.67f)
                curveToRelative(-4.65f, 0f, -7.184f, 4.149f, -7.184f, 6.998f)
                curveToRelative(0f, 2.294f, 2.2f, 3.299f, 4.25f, 3.299f)
                lineToRelative(-0.006f, -0.006f)
                curveToRelative(4.244f, 0f, 7.184f, -3.854f, 7.184f, -6.998f)
                curveToRelative(0f, -2.29f, -2.175f, -3.293f, -4.244f, -3.293f)
                close()
                moveToRelative(11.328f, 0f)
                curveToRelative(-4.65f, 0f, -7.184f, 4.149f, -7.184f, 6.998f)
                curveToRelative(0f, 2.294f, 2.2f, 3.299f, 4.25f, 3.299f)
                lineToRelative(-0.006f, -0.006f)
                curveTo(21.061f, 11.96f, 24f, 8.107f, 24f, 4.963f)
                curveToRelative(0f, -2.29f, -2.18f, -3.293f, -4.244f, -3.293f)
                close()
                moveTo(14.172f, 14.52f)
                lineToRelative(2.435f, 1.834f)
                curveToRelative(-2.17f, 2.07f, -6.124f, 3.525f, -9.353f, 3.17f)
                arcTo(8.913f, 8.913f, 0f, false, true, 0.23f, 14.541f)
                horizontalLineTo(0f)
                arcToRelative(9.598f, 9.598f, 0f, false, false, 8.828f, 7.758f)
                curveToRelative(3.814f, 0.24f, 7.323f, -0.905f, 9.947f, -3.13f)
                lineToRelative(-0.004f, 0.007f)
                lineToRelative(1.08f, 2.988f)
                lineToRelative(1.555f, -7.623f)
                lineToRelative(-7.234f, -0.02f)
                close()
            }
        }.build()
        return _Ifood!!
    }

@Suppress("ObjectPropertyName")
private var _Ifood: ImageVector? = null
