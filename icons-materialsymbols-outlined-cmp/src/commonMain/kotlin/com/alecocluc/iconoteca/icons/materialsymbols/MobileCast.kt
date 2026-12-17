package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MobileCast: ImageVector
    get() {
        if (_MobileCast != null) {
            return _MobileCast!!
        }
        _MobileCast = ImageVector.Builder(
            name = "MobileCast",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 920f)
                lineTo(200f, 765f)
                quadTo(265f, 765f, 310f, 810f)
                quadTo(355f, 855f, 355f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(415f, 920f)
                quadTo(415f, 830f, 352.5f, 767.5f)
                quadTo(290f, 705f, 200f, 705f)
                lineTo(200f, 645f)
                quadTo(314.58f, 645f, 394.79f, 725.21f)
                quadTo(475f, 805.42f, 475f, 920f)
                lineTo(415f, 920f)
                close()
                moveTo(535f, 920f)
                quadTo(535f, 780f, 437.64f, 682.5f)
                quadTo(340.28f, 585f, 200f, 585f)
                lineTo(200f, 525f)
                quadTo(282f, 525f, 354.08f, 556.11f)
                quadTo(426.16f, 587.21f, 479.48f, 640.54f)
                quadTo(532.79f, 693.86f, 563.9f, 765.95f)
                quadTo(595f, 838.04f, 595f, 920f)
                lineTo(535f, 920f)
                close()
                moveTo(759f, 100f)
                lineTo(759f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 759f, 423f)
                lineTo(759f, 860f)
                quadTo(759f, 884.75f, 741.38f, 902.37f)
                quadTo(723.75f, 920f, 699f, 920f)
                lineTo(699f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 465f)
                lineTo(200f, 465f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(699f, 40f)
                quadTo(723f, 40f, 741f, 58f)
                quadTo(759f, 76f, 759f, 100f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(699f, 920f)
                lineTo(699f, 100f)
                lineTo(699f, 920f)
                close()
            }
        }.build()
        return _MobileCast!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCast: ImageVector? = null
