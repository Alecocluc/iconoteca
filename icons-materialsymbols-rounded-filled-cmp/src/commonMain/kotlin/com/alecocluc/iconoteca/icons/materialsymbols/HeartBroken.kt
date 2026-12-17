package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HeartBroken: ImageVector
    get() {
        if (_HeartBroken != null) {
            return _HeartBroken!!
        }
        _HeartBroken = ImageVector.Builder(
            name = "HeartBroken",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458f, 839f)
                quadTo(447f, 834f, 439f, 826f)
                quadTo(325f, 713f, 254.5f, 638.5f)
                quadTo(184f, 564f, 145.5f, 511.5f)
                quadTo(107f, 459f, 93.5f, 420.5f)
                quadTo(80f, 382f, 80f, 340f)
                quadTo(80f, 248f, 144f, 184f)
                quadTo(208f, 120f, 300f, 120f)
                quadTo(366f, 120f, 417.5f, 141f)
                quadTo(469f, 162f, 455f, 210f)
                lineTo(411f, 362f)
                quadTo(406f, 376f, 415.5f, 388f)
                quadTo(425f, 400f, 440f, 400f)
                lineTo(521f, 400f)
                lineTo(486f, 691f)
                quadTo(485f, 699f, 492.5f, 700f)
                quadTo(500f, 701f, 502f, 694f)
                lineTo(591f, 399f)
                quadTo(596f, 385f, 586.5f, 372.5f)
                quadTo(577f, 360f, 562f, 360f)
                lineTo(480f, 360f)
                lineTo(543f, 171f)
                quadTo(554f, 138f, 588.5f, 129f)
                quadTo(623f, 120f, 660f, 120f)
                quadTo(752f, 120f, 816f, 184f)
                quadTo(880f, 248f, 880f, 340f)
                quadTo(880f, 382f, 866.5f, 421f)
                quadTo(853f, 460f, 814.5f, 512.5f)
                quadTo(776f, 565f, 706f, 639f)
                quadTo(636f, 713f, 523f, 826f)
                quadTo(515f, 834f, 504f, 839f)
                quadTo(493f, 844f, 481f, 844f)
                quadTo(469f, 844f, 458f, 839f)
                close()
            }
        }.build()
        return _HeartBroken!!
    }

@Suppress("ObjectPropertyName")
private var _HeartBroken: ImageVector? = null
