package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CarFanRecirculate: ImageVector
    get() {
        if (_CarFanRecirculate != null) {
            return _CarFanRecirculate!!
        }
        _CarFanRecirculate = ImageVector.Builder(
            name = "CarFanRecirculate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255f, 800f)
                quadTo(215f, 800f, 182.5f, 776.5f)
                quadTo(150f, 753f, 133f, 717f)
                lineTo(0f, 717f)
                lineTo(0f, 468f)
                quadTo(0f, 444f, 18f, 426f)
                quadTo(36f, 408f, 60f, 408f)
                lineTo(120f, 408f)
                lineTo(184f, 227f)
                quadTo(192f, 206f, 210f, 193f)
                quadTo(228f, 180f, 251f, 180f)
                lineTo(557f, 180f)
                quadTo(576f, 180f, 592f, 189f)
                quadTo(608f, 198f, 618f, 215f)
                lineTo(676f, 314f)
                lineTo(577f, 430f)
                lineTo(478f, 430f)
                lineTo(400f, 352f)
                lineTo(272f, 480f)
                lineTo(400f, 608f)
                lineTo(478f, 530f)
                lineTo(622f, 530f)
                lineTo(743f, 389f)
                lineTo(900f, 402f)
                quadTo(924f, 404f, 942f, 423.5f)
                quadTo(960f, 443f, 960f, 467f)
                lineTo(960f, 717f)
                lineTo(827f, 717f)
                quadTo(810f, 754f, 777.5f, 777f)
                quadTo(745f, 800f, 705f, 800f)
                quadTo(665f, 800f, 632.5f, 776.5f)
                quadTo(600f, 753f, 583f, 717f)
                lineTo(377f, 717f)
                quadTo(360f, 754f, 327.5f, 777f)
                quadTo(295f, 800f, 255f, 800f)
                close()
                moveTo(400f, 566f)
                lineTo(428f, 538f)
                lineTo(391f, 500f)
                lineTo(609f, 500f)
                lineTo(848f, 221f)
                lineTo(818f, 195f)
                lineTo(591f, 460f)
                lineTo(391f, 460f)
                lineTo(428f, 422f)
                lineTo(400f, 394f)
                lineTo(314f, 480f)
                lineTo(400f, 566f)
                close()
            }
        }.build()
        return _CarFanRecirculate!!
    }

@Suppress("ObjectPropertyName")
private var _CarFanRecirculate: ImageVector? = null
