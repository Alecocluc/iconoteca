package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Rocket: ImageVector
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
                moveTo(160f, 880f)
                lineTo(160f, 643f)
                quadTo(160f, 623f, 169.5f, 605f)
                quadTo(179f, 587f, 196f, 576f)
                lineTo(261f, 532f)
                quadTo(266f, 615f, 281f, 678.5f)
                quadTo(296f, 742f, 328f, 814f)
                lineTo(160f, 880f)
                close()
                moveTo(366f, 800f)
                quadTo(334f, 728f, 317f, 654f)
                quadTo(300f, 580f, 300f, 507f)
                quadTo(300f, 382f, 349.5f, 271.5f)
                quadTo(399f, 161f, 480f, 104f)
                quadTo(561f, 161f, 610.5f, 271.5f)
                quadTo(660f, 382f, 660f, 507f)
                quadTo(660f, 580f, 643f, 654f)
                quadTo(626f, 728f, 594f, 800f)
                lineTo(366f, 800f)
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
                moveTo(800f, 880f)
                lineTo(632f, 814f)
                quadTo(664f, 742f, 679f, 678.5f)
                quadTo(694f, 615f, 699f, 532f)
                lineTo(764f, 576f)
                quadTo(781f, 587f, 790.5f, 605f)
                quadTo(800f, 623f, 800f, 643f)
                lineTo(800f, 880f)
                close()
            }
        }.build()
        return _Rocket!!
    }

@Suppress("ObjectPropertyName")
private var _Rocket: ImageVector? = null
