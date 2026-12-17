package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NearbyOff: ImageVector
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
                lineTo(437f, 98f)
                quadTo(445f, 90f, 456.5f, 86f)
                quadTo(468f, 82f, 479f, 82f)
                quadTo(491f, 82f, 501.5f, 86f)
                quadTo(512f, 90f, 520f, 98f)
                lineTo(857f, 436f)
                quadTo(874f, 453f, 873.5f, 479f)
                quadTo(873f, 505f, 857f, 521f)
                lineTo(733f, 645f)
                close()
                moveTo(822f, 904f)
                lineTo(648f, 730f)
                lineTo(521f, 858f)
                quadTo(513f, 866f, 502f, 870f)
                quadTo(491f, 874f, 479f, 874f)
                quadTo(467f, 874f, 455.5f, 870f)
                quadTo(444f, 866f, 436f, 858f)
                lineTo(99f, 521f)
                quadTo(91f, 513f, 87f, 501.5f)
                quadTo(83f, 490f, 83f, 478f)
                quadTo(83f, 466f, 87f, 455f)
                quadTo(91f, 444f, 99f, 436f)
                lineTo(226f, 309f)
                lineTo(58f, 140f)
                lineTo(100f, 98f)
                lineTo(864f, 862f)
                lineTo(822f, 904f)
                close()
                moveTo(165f, 479f)
                lineTo(478f, 792f)
                lineTo(593f, 677f)
                lineTo(548f, 632f)
                lineTo(478f, 702f)
                lineTo(255f, 479f)
                lineTo(325f, 409f)
                lineTo(280f, 364f)
                lineTo(165f, 479f)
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
