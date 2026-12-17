package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PriceCheck: ImageVector
    get() {
        if (_PriceCheck != null) {
            return _PriceCheck!!
        }
        _PriceCheck = ImageVector.Builder(
            name = "PriceCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(558f, 754f)
                lineTo(777f, 535f)
                quadTo(786f, 526f, 798f, 526f)
                quadTo(810f, 526f, 819f, 535f)
                quadTo(828f, 544f, 828f, 556f)
                quadTo(828f, 568f, 819f, 577f)
                lineTo(579f, 817f)
                quadTo(570f, 826f, 558f, 826f)
                quadTo(546f, 826f, 537f, 817f)
                lineTo(409f, 689f)
                quadTo(400f, 680f, 400f, 668f)
                quadTo(400f, 656f, 409f, 647f)
                quadTo(418f, 638f, 430f, 638f)
                quadTo(442f, 638f, 451f, 647f)
                lineTo(558f, 754f)
                close()
                moveTo(270f, 568f)
                lineTo(270f, 553f)
                lineTo(190f, 553f)
                quadTo(177.25f, 553f, 168.63f, 544.32f)
                quadTo(160f, 535.65f, 160f, 522.82f)
                quadTo(160f, 510f, 168.63f, 501.5f)
                quadTo(177.25f, 493f, 190f, 493f)
                lineTo(380f, 493f)
                lineTo(380f, 388f)
                lineTo(191f, 388f)
                quadTo(177.82f, 388f, 168.91f, 379.09f)
                quadTo(160f, 370.17f, 160f, 357f)
                lineTo(160f, 193f)
                quadTo(160f, 180.25f, 168.63f, 171.62f)
                quadTo(177.25f, 163f, 190f, 163f)
                lineTo(270f, 163f)
                lineTo(270f, 148f)
                quadTo(270f, 135.25f, 278.68f, 126.62f)
                quadTo(287.35f, 118f, 300.18f, 118f)
                quadTo(313f, 118f, 321.5f, 126.62f)
                quadTo(330f, 135.25f, 330f, 148f)
                lineTo(330f, 163f)
                lineTo(410f, 163f)
                quadTo(422.75f, 163f, 431.38f, 171.68f)
                quadTo(440f, 180.35f, 440f, 193.18f)
                quadTo(440f, 206f, 431.38f, 214.5f)
                quadTo(422.75f, 223f, 410f, 223f)
                lineTo(220f, 223f)
                lineTo(220f, 328f)
                lineTo(409f, 328f)
                quadTo(422.17f, 328f, 431.09f, 336.91f)
                quadTo(440f, 345.83f, 440f, 359f)
                lineTo(440f, 523f)
                quadTo(440f, 535.75f, 431.38f, 544.37f)
                quadTo(422.75f, 553f, 410f, 553f)
                lineTo(330f, 553f)
                lineTo(330f, 568f)
                quadTo(330f, 580.75f, 321.32f, 589.37f)
                quadTo(312.65f, 598f, 299.82f, 598f)
                quadTo(287f, 598f, 278.5f, 589.37f)
                quadTo(270f, 580.75f, 270f, 568f)
                close()
            }
        }.build()
        return _PriceCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PriceCheck: ImageVector? = null
