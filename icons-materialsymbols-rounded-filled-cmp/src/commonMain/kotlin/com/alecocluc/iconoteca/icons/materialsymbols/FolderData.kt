package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FolderData: ImageVector
    get() {
        if (_FolderData != null) {
            return _FolderData!!
        }
        _FolderData = ImageVector.Builder(
            name = "FolderData",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560.5f, 899.5f)
                quadTo(540f, 879f, 540f, 850f)
                quadTo(540f, 829f, 551f, 811.5f)
                quadTo(562f, 794f, 580f, 786f)
                lineTo(580f, 543f)
                quadTo(562f, 535f, 551f, 518f)
                quadTo(540f, 501f, 540f, 480f)
                quadTo(540f, 451f, 560.5f, 430.5f)
                quadTo(581f, 410f, 610f, 410f)
                quadTo(639f, 410f, 659.5f, 430.5f)
                quadTo(680f, 451f, 680f, 480f)
                quadTo(680f, 501f, 669f, 518f)
                quadTo(658f, 535f, 640f, 543f)
                lineTo(640f, 678f)
                lineTo(820f, 618f)
                lineTo(820f, 543f)
                quadTo(802f, 535f, 791f, 518f)
                quadTo(780f, 501f, 780f, 480f)
                quadTo(780f, 451f, 800.5f, 430.5f)
                quadTo(821f, 410f, 850f, 410f)
                quadTo(879f, 410f, 899.5f, 430.5f)
                quadTo(920f, 451f, 920f, 480f)
                quadTo(920f, 501f, 909f, 518f)
                quadTo(898f, 535f, 880f, 543f)
                lineTo(880f, 618f)
                quadTo(880f, 638f, 869f, 653.5f)
                quadTo(858f, 669f, 839f, 675f)
                lineTo(640f, 741f)
                lineTo(640f, 786f)
                quadTo(658f, 794f, 669f, 811.5f)
                quadTo(680f, 829f, 680f, 850f)
                quadTo(680f, 879f, 659.5f, 899.5f)
                quadTo(639f, 920f, 610f, 920f)
                quadTo(581f, 920f, 560.5f, 899.5f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(396f, 160f)
                quadTo(408f, 160f, 419.5f, 165f)
                quadTo(431f, 170f, 439f, 178f)
                lineTo(481f, 220f)
                lineTo(828f, 220f)
                quadTo(855f, 220f, 874f, 239f)
                quadTo(893f, 258f, 893f, 285f)
                quadTo(893f, 312f, 874f, 331f)
                quadTo(855f, 350f, 828f, 350f)
                lineTo(610f, 350f)
                quadTo(556f, 350f, 518f, 388f)
                quadTo(480f, 426f, 480f, 480f)
                quadTo(480f, 508f, 490.5f, 532f)
                quadTo(501f, 556f, 520f, 574f)
                lineTo(520f, 756f)
                quadTo(510f, 765f, 502.5f, 776f)
                quadTo(495f, 787f, 490f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _FolderData!!
    }

@Suppress("ObjectPropertyName")
private var _FolderData: ImageVector? = null
