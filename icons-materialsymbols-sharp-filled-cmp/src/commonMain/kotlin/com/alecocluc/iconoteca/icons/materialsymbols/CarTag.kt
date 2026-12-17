package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CarTag: ImageVector
    get() {
        if (_CarTag != null) {
            return _CarTag!!
        }
        _CarTag = ImageVector.Builder(
            name = "CarTag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 486f)
                lineTo(174f, 200f)
                lineTo(390f, 200f)
                lineTo(390f, 260f)
                lineTo(218f, 260f)
                lineTo(163f, 426f)
                lineTo(515f, 426f)
                lineTo(632f, 536f)
                quadTo(610f, 538f, 595.5f, 554f)
                quadTo(581f, 570f, 581f, 592f)
                quadTo(581f, 614.5f, 597.33f, 630.25f)
                quadTo(613.67f, 646f, 637f, 646f)
                quadTo(660f, 646f, 675.5f, 630f)
                quadTo(691f, 614f, 691f, 591f)
                lineTo(710f, 609f)
                lineTo(800f, 519f)
                lineTo(800f, 840f)
                lineTo(720f, 840f)
                lineTo(720f, 756f)
                lineTo(160f, 756f)
                lineTo(160f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(245.76f, 646f)
                quadTo(269f, 646f, 284.5f, 630.25f)
                quadTo(300f, 614.5f, 300f, 592f)
                quadTo(300f, 568.67f, 284.25f, 552.33f)
                quadTo(268.5f, 536f, 246f, 536f)
                quadTo(222.67f, 536f, 206.33f, 552.26f)
                quadTo(190f, 568.53f, 190f, 591.76f)
                quadTo(190f, 615f, 206.26f, 630.5f)
                quadTo(222.53f, 646f, 245.76f, 646f)
                close()
                moveTo(704f, 531f)
                lineTo(450f, 276f)
                lineTo(450f, 50f)
                lineTo(675f, 50f)
                lineTo(930f, 305f)
                lineTo(704f, 531f)
                close()
                moveTo(600f, 230f)
                quadTo(612f, 230f, 621f, 221.37f)
                quadTo(630f, 212.75f, 630f, 200f)
                quadTo(630f, 188f, 621f, 179f)
                quadTo(612f, 170f, 599.5f, 170f)
                quadTo(587f, 170f, 578.5f, 179f)
                quadTo(570f, 188f, 570f, 200.5f)
                quadTo(570f, 213f, 578.63f, 221.5f)
                quadTo(587.25f, 230f, 600f, 230f)
                close()
            }
        }.build()
        return _CarTag!!
    }

@Suppress("ObjectPropertyName")
private var _CarTag: ImageVector? = null
