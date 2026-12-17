package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NearbyOff: ImageVector
    get() {
        if (_NearbyOff != null) {
            return _NearbyOff!!
        }
        _NearbyOff = ImageVector.Builder(
            name = "NearbyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(733f, 645f)
                lineTo(679f, 591f)
                lineTo(791f, 479f)
                lineTo(478f, 166f)
                lineTo(366f, 278f)
                lineTo(312f, 223f)
                lineTo(479f, 56f)
                lineTo(899f, 479f)
                lineTo(733f, 645f)
                close()
                moveTo(479f, 901f)
                lineTo(57f, 478f)
                lineTo(226f, 309f)
                lineTo(58f, 140f)
                lineTo(100f, 98f)
                lineTo(864f, 862f)
                lineTo(822f, 904f)
                lineTo(648f, 730f)
                lineTo(479f, 901f)
                close()
                moveTo(478f, 792f)
                lineTo(593f, 677f)
                lineTo(548f, 632f)
                lineTo(478f, 702f)
                lineTo(255f, 479f)
                lineTo(325f, 409f)
                lineTo(280f, 364f)
                lineTo(165f, 479f)
                lineTo(478f, 792f)
                close()
                moveTo(634f, 546f)
                lineTo(411f, 323f)
                lineTo(478f, 256f)
                lineTo(701f, 479f)
                lineTo(634f, 546f)
                close()
            }
        }.build()
        return _NearbyOff!!
    }

@Suppress("ObjectPropertyName")
private var _NearbyOff: ImageVector? = null
