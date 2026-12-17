package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HouseSiding: ImageVector
    get() {
        if (_HouseSiding != null) {
            return _HouseSiding!!
        }
        _HouseSiding = ImageVector.Builder(
            name = "HouseSiding",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 720f)
                lineTo(261f, 810f)
                quadTo(261f, 823f, 252.5f, 831.5f)
                quadTo(244f, 840f, 231f, 840f)
                quadTo(218f, 840f, 209.5f, 831.5f)
                quadTo(201f, 823f, 201f, 810f)
                lineTo(201f, 408f)
                lineTo(99f, 485f)
                quadTo(89f, 493f, 77.5f, 491.5f)
                quadTo(66f, 490f, 58f, 480f)
                quadTo(50f, 470f, 52f, 458f)
                quadTo(54f, 446f, 64f, 438f)
                lineTo(444f, 148f)
                quadTo(452f, 142f, 461f, 138.5f)
                quadTo(470f, 135f, 480f, 135f)
                quadTo(490f, 135f, 499f, 138.5f)
                quadTo(508f, 142f, 516f, 148f)
                lineTo(896f, 438f)
                quadTo(906f, 446f, 907.5f, 458f)
                quadTo(909f, 470f, 901f, 480f)
                quadTo(893f, 490f, 881.5f, 491.5f)
                quadTo(870f, 493f, 860f, 485f)
                lineTo(758f, 407f)
                lineTo(758f, 810f)
                quadTo(758f, 823f, 749.5f, 831.5f)
                quadTo(741f, 840f, 728f, 840f)
                quadTo(715f, 840f, 706.5f, 831.5f)
                quadTo(698f, 823f, 698f, 810f)
                lineTo(698f, 720f)
                lineTo(261f, 720f)
                close()
                moveTo(261f, 500f)
                lineTo(698f, 500f)
                lineTo(698f, 400f)
                lineTo(261f, 400f)
                lineTo(261f, 500f)
                close()
                moveTo(261f, 660f)
                lineTo(698f, 660f)
                lineTo(698f, 560f)
                lineTo(261f, 560f)
                lineTo(261f, 660f)
                close()
                moveTo(290f, 340f)
                lineTo(670f, 340f)
                lineTo(480f, 195f)
                lineTo(290f, 340f)
                close()
            }
        }.build()
        return _HouseSiding!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSiding: ImageVector? = null
