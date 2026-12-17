package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Keep: ImageVector
    get() {
        if (_Keep != null) {
            return _Keep!!
        }
        _Keep = ImageVector.Builder(
            name = "Keep",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(634f, 180f)
                lineTo(634f, 512f)
                lineTo(711f, 580f)
                quadTo(716f, 585f, 718f, 590.6f)
                quadTo(720f, 596.19f, 720f, 602.16f)
                lineTo(720f, 619.32f)
                quadTo(720f, 632f, 711.38f, 640.5f)
                quadTo(702.75f, 649f, 690f, 649f)
                lineTo(510f, 649f)
                lineTo(510f, 885f)
                quadTo(510f, 897.75f, 501.32f, 906.37f)
                quadTo(492.65f, 915f, 479.82f, 915f)
                quadTo(467f, 915f, 458.5f, 906.37f)
                quadTo(450f, 897.75f, 450f, 885f)
                lineTo(450f, 649f)
                lineTo(270f, 649f)
                quadTo(257.25f, 649f, 248.63f, 640.42f)
                quadTo(240f, 631.83f, 240f, 619.14f)
                lineTo(240f, 601.97f)
                quadTo(240f, 596f, 242f, 590.5f)
                quadTo(244f, 585f, 249f, 580f)
                lineTo(320f, 512f)
                lineTo(320f, 180f)
                lineTo(300f, 180f)
                quadTo(287.25f, 180f, 278.63f, 171.32f)
                quadTo(270f, 162.65f, 270f, 149.82f)
                quadTo(270f, 137f, 278.63f, 128.5f)
                quadTo(287.25f, 120f, 300f, 120f)
                lineTo(654f, 120f)
                quadTo(666.75f, 120f, 675.38f, 128.68f)
                quadTo(684f, 137.35f, 684f, 150.18f)
                quadTo(684f, 163f, 675.38f, 171.5f)
                quadTo(666.75f, 180f, 654f, 180f)
                lineTo(634f, 180f)
                close()
                moveTo(321f, 589f)
                lineTo(633f, 589f)
                lineTo(574f, 534f)
                lineTo(574f, 180f)
                lineTo(380f, 180f)
                lineTo(380f, 534f)
                lineTo(321f, 589f)
                close()
                moveTo(477f, 589f)
                close()
            }
        }.build()
        return _Keep!!
    }

@Suppress("ObjectPropertyName")
private var _Keep: ImageVector? = null
