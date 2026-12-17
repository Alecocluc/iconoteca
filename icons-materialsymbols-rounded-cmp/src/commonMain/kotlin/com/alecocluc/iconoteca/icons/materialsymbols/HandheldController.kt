package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HandheldController: ImageVector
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
                quadTo(40f, 279.25f, 57.63f, 261.62f)
                quadTo(75.25f, 244f, 100f, 244f)
                lineTo(286f, 244f)
                lineTo(286f, 180f)
                lineTo(234f, 180f)
                quadTo(221.25f, 180f, 212.63f, 171.32f)
                quadTo(204f, 162.65f, 204f, 149.82f)
                quadTo(204f, 137f, 212.63f, 128.5f)
                quadTo(221.25f, 120f, 234f, 120f)
                lineTo(398f, 120f)
                quadTo(410.75f, 120f, 419.38f, 128.68f)
                quadTo(428f, 137.35f, 428f, 150.18f)
                quadTo(428f, 163f, 419.38f, 171.5f)
                quadTo(410.75f, 180f, 398f, 180f)
                lineTo(346f, 180f)
                lineTo(346f, 244f)
                lineTo(491f, 244f)
                quadTo(503.44f, 244f, 514.72f, 249f)
                quadTo(526f, 254f, 534f, 262f)
                lineTo(880f, 610f)
                quadTo(920f, 650f, 920.5f, 706f)
                quadTo(921f, 762f, 880f, 801f)
                quadTo(841f, 840f, 785.5f, 840f)
                quadTo(730f, 840f, 691f, 801f)
                lineTo(608.41f, 717f)
                lineTo(439f, 717f)
                close()
                moveTo(444f, 552f)
                lineTo(347f, 552f)
                quadTo(343f, 594f, 370f, 625.5f)
                quadTo(397f, 657f, 439f, 657f)
                lineTo(548f, 657f)
                lineTo(444f, 552f)
                close()
                moveTo(492f, 304f)
                lineTo(100f, 304f)
                quadTo(100f, 381f, 150f, 436.5f)
                quadTo(200f, 492f, 275f, 492f)
                lineTo(469f, 492f)
                lineTo(734f, 759f)
                quadTo(756f, 781f, 786f, 781f)
                quadTo(816f, 781f, 838f, 758.5f)
                quadTo(860f, 736f, 860f, 705.33f)
                quadTo(860f, 674.65f, 838f, 653f)
                lineTo(492f, 304f)
                close()
                moveTo(492f, 304f)
                close()
            }
        }.build()
        return _HandheldController!!
    }

@Suppress("ObjectPropertyName")
private var _HandheldController: ImageVector? = null
