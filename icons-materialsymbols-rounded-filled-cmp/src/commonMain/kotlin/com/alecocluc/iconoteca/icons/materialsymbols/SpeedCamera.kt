package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SpeedCamera: ImageVector
    get() {
        if (_SpeedCamera != null) {
            return _SpeedCamera!!
        }
        _SpeedCamera = ImageVector.Builder(
            name = "SpeedCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(698f, 582f)
                lineTo(667f, 564f)
                quadTo(660f, 560f, 659f, 552f)
                quadTo(658f, 544f, 665f, 539f)
                lineTo(756f, 472f)
                quadTo(764f, 467f, 772.5f, 466f)
                quadTo(781f, 465f, 789f, 470f)
                lineTo(820f, 488f)
                quadTo(827f, 492f, 828f, 500f)
                quadTo(829f, 508f, 822f, 513f)
                lineTo(731f, 580f)
                quadTo(723f, 585f, 714.5f, 586f)
                quadTo(706f, 587f, 698f, 582f)
                close()
                moveTo(190f, 800f)
                quadTo(177f, 800f, 168.5f, 791.5f)
                quadTo(160f, 783f, 160f, 770f)
                quadTo(160f, 757f, 168.5f, 748.5f)
                quadTo(177f, 740f, 190f, 740f)
                lineTo(370f, 740f)
                lineTo(370f, 478f)
                lineTo(228f, 398f)
                quadTo(206f, 385f, 199.5f, 361f)
                quadTo(193f, 337f, 206f, 315f)
                lineTo(281f, 190f)
                quadTo(294f, 169f, 317.5f, 162.5f)
                quadTo(341f, 156f, 362f, 168f)
                lineTo(717f, 368f)
                quadTo(731f, 376f, 732.5f, 392f)
                quadTo(734f, 408f, 720f, 418f)
                lineTo(553f, 541f)
                quadTo(539f, 552f, 521.5f, 553f)
                quadTo(504f, 554f, 488f, 545f)
                lineTo(430f, 512f)
                lineTo(430f, 740f)
                quadTo(430f, 765f, 412.5f, 782.5f)
                quadTo(395f, 800f, 370f, 800f)
                lineTo(190f, 800f)
                close()
            }
        }.build()
        return _SpeedCamera!!
    }

@Suppress("ObjectPropertyName")
private var _SpeedCamera: ImageVector? = null
