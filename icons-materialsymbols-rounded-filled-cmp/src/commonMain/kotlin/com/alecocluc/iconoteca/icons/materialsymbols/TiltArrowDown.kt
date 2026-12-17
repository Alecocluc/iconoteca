package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TiltArrowDown: ImageVector
    get() {
        if (_TiltArrowDown != null) {
            return _TiltArrowDown!!
        }
        _TiltArrowDown = ImageVector.Builder(
            name = "TiltArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 840f)
                quadTo(196f, 840f, 178f, 822f)
                quadTo(160f, 804f, 160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764f, 120f, 782f, 138f)
                quadTo(800f, 156f, 800f, 180f)
                lineTo(800f, 780f)
                quadTo(800f, 804f, 782f, 822f)
                quadTo(764f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(450f, 547f)
                lineTo(397f, 494f)
                quadTo(388f, 485f, 376f, 485f)
                quadTo(364f, 485f, 355f, 494f)
                quadTo(346f, 503f, 346f, 515f)
                quadTo(346f, 527f, 355f, 536f)
                lineTo(459f, 640f)
                quadTo(468f, 649f, 480f, 649f)
                quadTo(492f, 649f, 501f, 640f)
                lineTo(605f, 536f)
                quadTo(614f, 527f, 614f, 515f)
                quadTo(614f, 503f, 605f, 494f)
                quadTo(596f, 485f, 584f, 485f)
                quadTo(572f, 485f, 563f, 494f)
                lineTo(510f, 547f)
                lineTo(510f, 350f)
                quadTo(510f, 337f, 501.5f, 328.5f)
                quadTo(493f, 320f, 480f, 320f)
                quadTo(467f, 320f, 458.5f, 328.5f)
                quadTo(450f, 337f, 450f, 350f)
                lineTo(450f, 547f)
                close()
            }
        }.build()
        return _TiltArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _TiltArrowDown: ImageVector? = null
