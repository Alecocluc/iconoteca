package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Rocket: ImageVector
    get() {
        if (_Rocket != null) {
            return _Rocket!!
        }
        _Rocket = ImageVector.Builder(
            name = "Rocket",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201f, 864f)
                quadTo(186f, 870f, 173f, 861f)
                quadTo(160f, 852f, 160f, 836f)
                lineTo(160f, 643f)
                quadTo(160f, 623f, 169.5f, 605f)
                quadTo(179f, 587f, 196f, 576f)
                lineTo(261f, 532f)
                quadTo(266f, 615f, 281f, 678.5f)
                quadTo(296f, 742f, 328f, 814f)
                lineTo(201f, 864f)
                close()
                moveTo(384f, 800f)
                quadTo(375f, 800f, 367.5f, 793.5f)
                quadTo(360f, 787f, 355f, 776f)
                quadTo(327f, 714f, 313.5f, 648f)
                quadTo(300f, 582f, 300f, 507f)
                quadTo(300f, 392f, 342f, 288f)
                quadTo(384f, 184f, 456f, 122f)
                quadTo(461f, 118f, 467f, 116f)
                quadTo(473f, 114f, 480f, 114f)
                quadTo(487f, 114f, 493f, 116f)
                quadTo(499f, 118f, 504f, 122f)
                quadTo(576f, 184f, 618f, 288f)
                quadTo(660f, 392f, 660f, 507f)
                quadTo(660f, 583f, 646.5f, 648.5f)
                quadTo(633f, 714f, 605f, 776f)
                quadTo(600f, 787f, 592.5f, 793.5f)
                quadTo(585f, 800f, 576f, 800f)
                lineTo(384f, 800f)
                close()
                moveTo(529.5f, 489.5f)
                quadTo(550f, 469f, 550f, 440f)
                quadTo(550f, 411f, 529.5f, 390.5f)
                quadTo(509f, 370f, 480f, 370f)
                quadTo(451f, 370f, 430.5f, 390.5f)
                quadTo(410f, 411f, 410f, 440f)
                quadTo(410f, 469f, 430.5f, 489.5f)
                quadTo(451f, 510f, 480f, 510f)
                quadTo(509f, 510f, 529.5f, 489.5f)
                close()
                moveTo(759f, 864f)
                lineTo(632f, 814f)
                quadTo(664f, 742f, 679f, 678.5f)
                quadTo(694f, 615f, 699f, 532f)
                lineTo(764f, 576f)
                quadTo(781f, 587f, 790.5f, 605f)
                quadTo(800f, 623f, 800f, 643f)
                lineTo(800f, 836f)
                quadTo(800f, 852f, 787f, 861f)
                quadTo(774f, 870f, 759f, 864f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
