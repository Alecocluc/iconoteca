package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HeartMinus: ImageVector
    get() {
        if (_HeartMinus != null) {
            return _HeartMinus!!
        }
        _HeartMinus = ImageVector.Builder(
            name = "HeartMinus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(630f, 550f)
                quadTo(617f, 550f, 608.5f, 541.5f)
                quadTo(600f, 533f, 600f, 520f)
                quadTo(600f, 507f, 608.5f, 498.5f)
                quadTo(617f, 490f, 630f, 490f)
                lineTo(890f, 490f)
                quadTo(903f, 490f, 911.5f, 498.5f)
                quadTo(920f, 507f, 920f, 520f)
                quadTo(920f, 533f, 911.5f, 541.5f)
                quadTo(903f, 550f, 890f, 550f)
                lineTo(630f, 550f)
                close()
                moveTo(418.5f, 816f)
                quadTo(408f, 812f, 400f, 804f)
                quadTo(354f, 763f, 292f, 710f)
                quadTo(230f, 657f, 174f, 597f)
                quadTo(118f, 537f, 79f, 471f)
                quadTo(40f, 405f, 40f, 337f)
                quadTo(40f, 247f, 100.5f, 183.5f)
                quadTo(161f, 120f, 250f, 120f)
                quadTo(307f, 120f, 355.5f, 147f)
                quadTo(404f, 174f, 440f, 225f)
                quadTo(482f, 171f, 529f, 145.5f)
                quadTo(576f, 120f, 630f, 120f)
                quadTo(689f, 120f, 737f, 151.5f)
                quadTo(785f, 183f, 812f, 231f)
                quadTo(822f, 249f, 811f, 265.5f)
                quadTo(800f, 282f, 780f, 280f)
                lineTo(766f, 280f)
                quadTo(661f, 280f, 590.5f, 350f)
                quadTo(520f, 420f, 520f, 520f)
                quadTo(520f, 562f, 535f, 603.5f)
                quadTo(550f, 645f, 580f, 676f)
                quadTo(588f, 685f, 587.5f, 697.5f)
                quadTo(587f, 710f, 578f, 718f)
                lineTo(480f, 804f)
                quadTo(472f, 812f, 461.5f, 816f)
                quadTo(451f, 820f, 440f, 820f)
                quadTo(429f, 820f, 418.5f, 816f)
                close()
            }
        }.build()
        return _HeartMinus!!
    }

@Suppress("ObjectPropertyName")
private var _HeartMinus: ImageVector? = null
