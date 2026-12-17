package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CarFanLowMidLeft: ImageVector
    get() {
        if (_CarFanLowMidLeft != null) {
            return _CarFanLowMidLeft!!
        }
        _CarFanLowMidLeft = ImageVector.Builder(
            name = "CarFanLowMidLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(538f, 920f)
                lineTo(419f, 718f)
                lineTo(145f, 718f)
                quadTo(123f, 718f, 106.5f, 704.5f)
                quadTo(90f, 691f, 86f, 670f)
                lineTo(40f, 432f)
                quadTo(31f, 389f, 59f, 355f)
                quadTo(87f, 321f, 131f, 321f)
                quadTo(163f, 321f, 188.5f, 341.5f)
                quadTo(214f, 362f, 223f, 394f)
                lineTo(285f, 617f)
                lineTo(396f, 617f)
                quadTo(412f, 617f, 426f, 625f)
                quadTo(440f, 633f, 448f, 647f)
                lineTo(590f, 890f)
                lineTo(538f, 920f)
                close()
                moveTo(111f, 262f)
                quadTo(82f, 262f, 61f, 241f)
                quadTo(40f, 220f, 40f, 191f)
                quadTo(40f, 162f, 61f, 141f)
                quadTo(82f, 120f, 111f, 120f)
                quadTo(140f, 120f, 161f, 141f)
                quadTo(182f, 162f, 182f, 191f)
                quadTo(182f, 220f, 161f, 241f)
                quadTo(140f, 262f, 111f, 262f)
                close()
                moveTo(525f, 438f)
                lineTo(335f, 248f)
                lineTo(525f, 58f)
                lineTo(567f, 100f)
                lineTo(450f, 217f)
                lineTo(719f, 217f)
                lineTo(719f, 277f)
                lineTo(449f, 277f)
                lineTo(567f, 396f)
                lineTo(525f, 438f)
                close()
                moveTo(731f, 744f)
                lineTo(540f, 554f)
                lineTo(583f, 511f)
                lineTo(701f, 628f)
                lineTo(701f, 360f)
                lineTo(761f, 360f)
                lineTo(761f, 629f)
                lineTo(878f, 512f)
                lineTo(920f, 554f)
                lineTo(731f, 744f)
                close()
            }
        }.build()
        return _CarFanLowMidLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CarFanLowMidLeft: ImageVector? = null
