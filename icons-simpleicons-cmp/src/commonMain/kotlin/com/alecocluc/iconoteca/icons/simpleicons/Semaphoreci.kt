package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Semaphoreci: ImageVector
    get() {
        if (_Semaphoreci != null) {
            return _Semaphoreci!!
        }
        _Semaphoreci = ImageVector.Builder(
            name = "Semaphoreci",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.50314f, 13.2549f)
                lineToRelative(-4.15781f, -4.22828f)
                arcToRelative(3.03814f, 3.03814f, 0f, false, false, -4.3591f, 0f)
                lineTo(9.6943f, 12.374f)
                arcToRelative(1.20701f, 1.20701f, 0f, false, true, -1.7213f, 0f)
                lineToRelative(-1.63096f, -1.6587f)
                lineToRelative(4.1578f, -4.22866f)
                arcToRelative(6.53247f, 6.53247f, 0f, false, true, 9.34234f, 0f)
                lineTo(24f, 10.71531f)
                close()
                moveTo(8.82879f, 19.47925f)
                arcToRelative(6.52947f, 6.52947f, 0f, false, true, -4.67098f, -1.9657f)
                lineTo(0f, 13.295f)
                lineToRelative(2.48674f, -2.52872f)
                lineToRelative(4.15744f, 4.21816f)
                arcToRelative(3.05613f, 3.05613f, 0f, false, false, 4.3591f, 0f)
                lineToRelative(3.29191f, -3.34814f)
                arcToRelative(1.20701f, 1.20701f, 0f, false, true, 1.7213f, 0f)
                lineToRelative(1.63097f, 1.6587f)
                lineToRelative(-4.14732f, 4.22866f)
                arcToRelative(6.5186f, 6.5186f, 0f, false, true, -4.67135f, 1.95558f)
                close()
            }
        }.build()
        return _Semaphoreci!!
    }

@Suppress("ObjectPropertyName")
private var _Semaphoreci: ImageVector? = null
