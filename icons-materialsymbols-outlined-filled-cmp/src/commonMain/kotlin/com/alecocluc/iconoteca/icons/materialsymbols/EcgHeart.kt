package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EcgHeart: ImageVector
    get() {
        if (_EcgHeart != null) {
            return _EcgHeart!!
        }
        _EcgHeart = ImageVector.Builder(
            name = "EcgHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(645f, 120f)
                quadTo(745f, 120f, 812.5f, 194f)
                quadTo(880f, 268f, 880f, 370f)
                quadTo(880f, 388f, 878f, 405.5f)
                quadTo(876f, 423f, 871f, 440f)
                lineTo(621f, 440f)
                lineTo(553f, 338f)
                quadTo(548f, 330f, 539f, 325f)
                quadTo(530f, 320f, 520f, 320f)
                quadTo(507f, 320f, 496.5f, 328f)
                quadTo(486f, 336f, 482f, 348f)
                lineTo(428f, 510f)
                lineTo(393f, 458f)
                quadTo(388f, 450f, 379f, 445f)
                quadTo(370f, 440f, 360f, 440f)
                lineTo(89f, 440f)
                quadTo(84f, 423f, 82f, 405.5f)
                quadTo(80f, 388f, 80f, 371f)
                quadTo(80f, 268f, 147f, 194f)
                quadTo(214f, 120f, 314f, 120f)
                quadTo(362f, 120f, 404.5f, 139f)
                quadTo(447f, 158f, 480f, 192f)
                quadTo(512f, 158f, 554.5f, 139f)
                quadTo(597f, 120f, 645f, 120f)
                close()
                moveTo(480f, 840f)
                quadTo(462f, 840f, 445.5f, 833.5f)
                quadTo(429f, 827f, 416f, 814f)
                lineTo(148f, 545f)
                quadTo(142f, 539f, 137f, 533f)
                quadTo(132f, 527f, 127f, 520f)
                lineTo(338f, 520f)
                lineTo(406f, 622f)
                quadTo(411f, 630f, 420f, 635f)
                quadTo(429f, 640f, 439f, 640f)
                quadTo(452f, 640f, 463f, 632f)
                quadTo(474f, 624f, 478f, 612f)
                lineTo(532f, 450f)
                lineTo(566f, 502f)
                quadTo(572f, 510f, 581f, 515f)
                quadTo(590f, 520f, 600f, 520f)
                lineTo(832f, 520f)
                lineTo(822f, 532f)
                lineTo(812f, 544f)
                lineTo(543f, 814f)
                quadTo(530f, 827f, 514f, 833.5f)
                quadTo(498f, 840f, 480f, 840f)
                close()
            }
        }.build()
        return _EcgHeart!!
    }

@Suppress("ObjectPropertyName")
private var _EcgHeart: ImageVector? = null
