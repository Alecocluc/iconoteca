package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MobileChat: ImageVector
    get() {
        if (_MobileChat != null) {
            return _MobileChat!!
        }
        _MobileChat = ImageVector.Builder(
            name = "MobileChat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(730f, 340f)
                lineTo(550f, 340f)
                quadTo(512f, 340f, 486f, 366f)
                quadTo(460f, 392f, 460f, 430f)
                lineTo(460f, 760f)
                quadTo(460f, 780f, 470.5f, 794f)
                quadTo(481f, 808f, 497f, 815f)
                quadTo(513f, 822f, 530.5f, 819f)
                quadTo(548f, 816f, 562f, 802f)
                lineTo(625f, 740f)
                lineTo(730f, 740f)
                quadTo(743f, 740f, 751.5f, 748.5f)
                quadTo(760f, 757f, 760f, 770f)
                lineTo(760f, 860f)
                quadTo(760f, 885f, 742.5f, 902.5f)
                quadTo(725f, 920f, 700f, 920f)
                lineTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 75f, 217.5f, 57.5f)
                quadTo(235f, 40f, 260f, 40f)
                lineTo(700f, 40f)
                quadTo(725f, 40f, 742.5f, 57.5f)
                quadTo(760f, 75f, 760f, 100f)
                lineTo(760f, 310f)
                quadTo(760f, 323f, 751.5f, 331.5f)
                quadTo(743f, 340f, 730f, 340f)
                close()
                moveTo(850f, 680f)
                lineTo(600f, 680f)
                lineTo(546f, 734f)
                quadTo(542f, 738f, 537.5f, 739f)
                quadTo(533f, 740f, 529f, 738f)
                quadTo(525f, 736f, 522.5f, 732.5f)
                quadTo(520f, 729f, 520f, 724f)
                lineTo(520f, 430f)
                quadTo(520f, 417f, 528.5f, 408.5f)
                quadTo(537f, 400f, 550f, 400f)
                lineTo(850f, 400f)
                quadTo(863f, 400f, 871.5f, 408.5f)
                quadTo(880f, 417f, 880f, 430f)
                lineTo(880f, 650f)
                quadTo(880f, 663f, 871.5f, 671.5f)
                quadTo(863f, 680f, 850f, 680f)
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
            }
        }.build()
        return _MobileChat!!
    }

@Suppress("ObjectPropertyName")
private var _MobileChat: ImageVector? = null
