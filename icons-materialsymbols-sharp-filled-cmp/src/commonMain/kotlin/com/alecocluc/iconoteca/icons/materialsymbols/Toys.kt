package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Toys: ImageVector
    get() {
        if (_Toys != null) {
            return _Toys!!
        }
        _Toys = ImageVector.Builder(
            name = "Toys",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(276f, 800f)
                quadTo(231f, 800f, 196.5f, 766.5f)
                quadTo(162f, 733f, 159f, 685f)
                lineTo(81f, 685f)
                lineTo(81f, 403f)
                lineTo(192f, 403f)
                lineTo(111f, 318f)
                lineTo(70f, 359f)
                lineTo(26f, 315f)
                lineTo(151f, 190f)
                lineTo(195f, 234f)
                lineTo(154f, 275f)
                lineTo(226f, 352f)
                lineTo(290f, 160f)
                lineTo(674f, 160f)
                lineTo(747f, 401f)
                lineTo(880f, 401f)
                lineTo(880f, 685f)
                lineTo(802f, 685f)
                quadTo(799f, 733f, 764.5f, 766.5f)
                quadTo(730f, 800f, 685f, 800f)
                quadTo(643f, 800f, 611.5f, 771f)
                quadTo(580f, 742f, 572f, 700f)
                lineTo(389f, 700f)
                quadTo(381f, 742f, 349.5f, 771f)
                quadTo(318f, 800f, 276f, 800f)
                close()
                moveTo(274f, 399f)
                lineTo(449f, 399f)
                lineTo(449f, 220f)
                lineTo(334f, 220f)
                lineTo(274f, 399f)
                close()
                moveTo(509f, 399f)
                lineTo(684f, 399f)
                lineTo(629f, 220f)
                lineTo(509f, 220f)
                lineTo(509f, 399f)
                close()
                moveTo(276f, 740f)
                quadTo(302f, 740f, 319f, 723f)
                quadTo(336f, 706f, 336f, 680f)
                quadTo(336f, 654f, 319f, 637f)
                quadTo(302f, 620f, 276f, 620f)
                quadTo(250f, 620f, 233f, 637f)
                quadTo(216f, 654f, 216f, 680f)
                quadTo(216f, 706f, 233f, 723f)
                quadTo(250f, 740f, 276f, 740f)
                close()
                moveTo(685f, 740f)
                quadTo(711f, 740f, 728f, 723f)
                quadTo(745f, 706f, 745f, 680f)
                quadTo(745f, 654f, 728f, 637f)
                quadTo(711f, 620f, 685f, 620f)
                quadTo(659f, 620f, 642f, 637f)
                quadTo(625f, 654f, 625f, 680f)
                quadTo(625f, 706f, 642f, 723f)
                quadTo(659f, 740f, 685f, 740f)
                close()
            }
        }.build()
        return _Toys!!
    }

@Suppress("ObjectPropertyName")
private var _Toys: ImageVector? = null
