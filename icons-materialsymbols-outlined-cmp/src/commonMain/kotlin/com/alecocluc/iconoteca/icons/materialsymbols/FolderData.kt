package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FolderData: ImageVector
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
                moveTo(560.5f, 899.44f)
                quadTo(540f, 878.87f, 540f, 850f)
                quadTo(540f, 829f, 551f, 811.5f)
                quadTo(562f, 794f, 580f, 786f)
                lineTo(580f, 543f)
                quadTo(562f, 535f, 551f, 518f)
                quadTo(540f, 501f, 540f, 480.46f)
                quadTo(540f, 451f, 560.59f, 430.5f)
                quadTo(581.18f, 410f, 610.09f, 410f)
                quadTo(639f, 410f, 659.5f, 430.56f)
                quadTo(680f, 451.12f, 680f, 480f)
                quadTo(680f, 501f, 669f, 518f)
                quadTo(658f, 535f, 640f, 543f)
                lineTo(640f, 678f)
                lineTo(820f, 618f)
                lineTo(820f, 543f)
                quadTo(802f, 535f, 791f, 518f)
                quadTo(780f, 501f, 780f, 480.46f)
                quadTo(780f, 451f, 800.59f, 430.5f)
                quadTo(821.18f, 410f, 850.09f, 410f)
                quadTo(879f, 410f, 899.5f, 430.56f)
                quadTo(920f, 451.12f, 920f, 480f)
                quadTo(920f, 501f, 909f, 518f)
                quadTo(898f, 535f, 880f, 543f)
                lineTo(880f, 661.4f)
                lineTo(640f, 741f)
                lineTo(640f, 786f)
                quadTo(658f, 794f, 669f, 811.5f)
                quadTo(680f, 829f, 680f, 849.54f)
                quadTo(680f, 879f, 659.41f, 899.5f)
                quadTo(638.82f, 920f, 609.91f, 920f)
                quadTo(581f, 920f, 560.5f, 899.44f)
                close()
                moveTo(140f, 800f)
                lineTo(140f, 220f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(820f, 220f)
                quadTo(844.75f, 220f, 862.38f, 237.62f)
                quadTo(880f, 255.25f, 880f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(480f, 740f)
                lineTo(480f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _FolderData!!
    }

@Suppress("ObjectPropertyName")
private var _FolderData: ImageVector? = null
