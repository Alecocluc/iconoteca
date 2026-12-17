package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HandheldController: ImageVector
    get() {
        if (_HandheldController != null) {
            return _HandheldController!!
        }
        _HandheldController = ImageVector.Builder(
            name = "HandheldController",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(439f, 717f)
                quadTo(373f, 717f, 328f, 668.5f)
                quadTo(283f, 620f, 274f, 552f)
                quadTo(174f, 551f, 107f, 478f)
                quadTo(40f, 405f, 40f, 304f)
                quadTo(40f, 279f, 57.5f, 261.5f)
                quadTo(75f, 244f, 100f, 244f)
                lineTo(286f, 244f)
                lineTo(286f, 180f)
                lineTo(234f, 180f)
                quadTo(221f, 180f, 212.5f, 171.5f)
                quadTo(204f, 163f, 204f, 150f)
                quadTo(204f, 137f, 212.5f, 128.5f)
                quadTo(221f, 120f, 234f, 120f)
                lineTo(398f, 120f)
                quadTo(411f, 120f, 419.5f, 128.5f)
                quadTo(428f, 137f, 428f, 150f)
                quadTo(428f, 163f, 419.5f, 171.5f)
                quadTo(411f, 180f, 398f, 180f)
                lineTo(346f, 180f)
                lineTo(346f, 244f)
                lineTo(491f, 244f)
                quadTo(503f, 244f, 514.5f, 249f)
                quadTo(526f, 254f, 534f, 262f)
                lineTo(880f, 610f)
                quadTo(920f, 650f, 920.5f, 706f)
                quadTo(921f, 762f, 880f, 801f)
                quadTo(841f, 840f, 785.5f, 840f)
                quadTo(730f, 840f, 691f, 801f)
                lineTo(608f, 717f)
                lineTo(439f, 717f)
                close()
                moveTo(444f, 552f)
                lineTo(347f, 552f)
                quadTo(343f, 594f, 370f, 625.5f)
                quadTo(397f, 657f, 439f, 657f)
                lineTo(548f, 657f)
                lineTo(444f, 552f)
                close()
            }
        }.build()
        return _HandheldController!!
    }

@Suppress("ObjectPropertyName")
private var _HandheldController: ImageVector? = null
