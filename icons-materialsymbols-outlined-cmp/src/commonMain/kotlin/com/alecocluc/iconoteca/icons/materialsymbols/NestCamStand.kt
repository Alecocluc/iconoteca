package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NestCamStand: ImageVector
    get() {
        if (_NestCamStand != null) {
            return _NestCamStand!!
        }
        _NestCamStand = ImageVector.Builder(
            name = "NestCamStand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 292f)
                quadTo(310f, 321f, 279f, 370f)
                quadTo(248f, 419f, 244f, 479f)
                lineTo(219f, 780f)
                lineTo(742f, 780f)
                lineTo(716f, 478f)
                quadTo(712f, 418f, 681f, 369.5f)
                quadTo(650f, 321f, 600f, 292f)
                lineTo(600f, 400f)
                quadTo(600f, 450f, 565f, 485f)
                quadTo(530f, 520f, 480f, 520f)
                quadTo(430f, 520f, 395f, 485f)
                quadTo(360f, 450f, 360f, 400f)
                lineTo(360f, 292f)
                close()
                moveTo(522.5f, 442.5f)
                quadTo(540f, 425f, 540f, 400f)
                lineTo(540f, 240f)
                quadTo(540f, 215f, 522.5f, 197.5f)
                quadTo(505f, 180f, 480f, 180f)
                quadTo(455f, 180f, 437.5f, 197.5f)
                quadTo(420f, 215f, 420f, 240f)
                lineTo(420f, 400f)
                quadTo(420f, 425f, 437.5f, 442.5f)
                quadTo(455f, 460f, 480f, 460f)
                quadTo(505f, 460f, 522.5f, 442.5f)
                close()
                moveTo(218f, 840f)
                quadTo(192f, 840f, 174f, 820.5f)
                quadTo(156f, 801f, 158f, 775f)
                lineTo(184f, 472f)
                quadTo(190f, 387f, 238.5f, 322f)
                quadTo(287f, 257f, 361f, 225f)
                quadTo(367f, 180f, 400.5f, 150f)
                quadTo(434f, 120f, 480f, 120f)
                quadTo(526f, 120f, 559.5f, 150f)
                quadTo(593f, 180f, 599f, 225f)
                quadTo(673f, 257f, 721.5f, 322f)
                quadTo(770f, 387f, 776f, 472f)
                lineTo(802f, 775f)
                quadTo(804f, 801f, 786f, 820.5f)
                quadTo(768f, 840f, 742f, 840f)
                lineTo(218f, 840f)
                close()
            }
        }.build()
        return _NestCamStand!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamStand: ImageVector? = null
