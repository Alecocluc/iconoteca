package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.IndeterminateQuestionBox: ImageVector
    get() {
        if (_IndeterminateQuestionBox != null) {
            return _IndeterminateQuestionBox!!
        }
        _IndeterminateQuestionBox = ImageVector.Builder(
            name = "IndeterminateQuestionBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 608f)
                lineTo(180f, 608f)
                lineTo(180f, 780f)
                lineTo(352f, 780f)
                lineTo(352f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(780f, 840f)
                lineTo(608f, 840f)
                lineTo(608f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 608f)
                lineTo(840f, 608f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                close()
                moveTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(352f, 120f)
                lineTo(352f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 352f)
                lineTo(120f, 352f)
                lineTo(120f, 180f)
                close()
                moveTo(840f, 180f)
                lineTo(840f, 352f)
                lineTo(780f, 352f)
                lineTo(780f, 180f)
                lineTo(608f, 180f)
                lineTo(608f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                close()
                moveTo(504f, 703.97f)
                quadTo(515f, 692.94f, 515f, 676.97f)
                quadTo(515f, 661f, 503.97f, 650f)
                quadTo(492.94f, 639f, 476.97f, 639f)
                quadTo(461f, 639f, 450f, 650.03f)
                quadTo(439f, 661.06f, 439f, 677.03f)
                quadTo(439f, 693f, 450.03f, 704f)
                quadTo(461.06f, 715f, 477.03f, 715f)
                quadTo(493f, 715f, 504f, 703.97f)
                close()
                moveTo(444f, 567f)
                lineTo(501f, 567f)
                quadTo(501f, 538f, 510.5f, 518f)
                quadTo(520f, 498f, 546f, 472f)
                quadTo(578f, 440f, 591.5f, 414.5f)
                quadTo(605f, 389f, 605f, 360.43f)
                quadTo(605f, 309f, 569.39f, 277f)
                quadTo(533.78f, 245f, 479f, 245f)
                quadTo(429f, 245f, 392f, 268.5f)
                quadTo(355f, 292f, 338f, 337f)
                lineTo(391f, 359f)
                quadTo(405f, 333f, 428f, 317.5f)
                quadTo(451f, 302f, 479.02f, 302f)
                quadTo(510.28f, 302f, 529.14f, 319f)
                quadTo(548f, 336f, 548f, 362f)
                quadTo(548f, 382f, 537f, 400.5f)
                quadTo(526f, 419f, 500f, 444f)
                quadTo(467f, 476f, 455.5f, 500.5f)
                quadTo(444f, 525f, 444f, 567f)
                close()
            }
        }.build()
        return _IndeterminateQuestionBox!!
    }

@Suppress("ObjectPropertyName")
private var _IndeterminateQuestionBox: ImageVector? = null
