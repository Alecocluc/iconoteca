package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FlashlightOn: ImageVector
    get() {
        if (_FlashlightOn != null) {
            return _FlashlightOn!!
        }
        _FlashlightOn = ImageVector.Builder(
            name = "FlashlightOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 820f)
                lineTo(330f, 437f)
                lineTo(250f, 320f)
                quadTo(244.62f, 312.27f, 242.31f, 303.77f)
                quadTo(240f, 295.27f, 240f, 286f)
                lineTo(240f, 140f)
                quadTo(240f, 115.25f, 257.63f, 97.62f)
                quadTo(275.25f, 80f, 300f, 80f)
                lineTo(660f, 80f)
                quadTo(684.75f, 80f, 702.38f, 97.62f)
                quadTo(720f, 115.25f, 720f, 140f)
                lineTo(720f, 286f)
                quadTo(720f, 295.27f, 717.69f, 303.77f)
                quadTo(715.38f, 312.27f, 710f, 320f)
                lineTo(630f, 437f)
                lineTo(630f, 820f)
                quadTo(630f, 844.75f, 612.38f, 862.37f)
                quadTo(594.75f, 880f, 570f, 880f)
                lineTo(390f, 880f)
                quadTo(365.25f, 880f, 347.63f, 862.37f)
                quadTo(330f, 844.75f, 330f, 820f)
                close()
                moveTo(444f, 619.18f)
                quadTo(429f, 604.35f, 429f, 583.18f)
                quadTo(429f, 562f, 443.82f, 547f)
                quadTo(458.65f, 532f, 479.82f, 532f)
                quadTo(501f, 532f, 516f, 546.82f)
                quadTo(531f, 561.65f, 531f, 582.82f)
                quadTo(531f, 604f, 516.18f, 619f)
                quadTo(501.35f, 634f, 480.18f, 634f)
                quadTo(459f, 634f, 444f, 619.18f)
                close()
                moveTo(300f, 196f)
                lineTo(660f, 196f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 196f)
                close()
                moveTo(660f, 256f)
                lineTo(300f, 256f)
                lineTo(300f, 291f)
                lineTo(390f, 422f)
                lineTo(390f, 820f)
                lineTo(570f, 820f)
                lineTo(570f, 422f)
                lineTo(660f, 291f)
                lineTo(660f, 256f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _FlashlightOn!!
    }

@Suppress("ObjectPropertyName")
private var _FlashlightOn: ImageVector? = null
