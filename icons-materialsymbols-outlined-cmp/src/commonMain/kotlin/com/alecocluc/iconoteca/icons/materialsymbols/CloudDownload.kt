package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CloudDownload: ImageVector
    get() {
        if (_CloudDownload != null) {
            return _CloudDownload!!
        }
        _CloudDownload = ImageVector.Builder(
            name = "CloudDownload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 800f)
                quadTo(163f, 800f, 101.5f, 738.5f)
                quadTo(40f, 677f, 40f, 589f)
                quadTo(40f, 510f, 90.5f, 451.5f)
                quadTo(141f, 393f, 217f, 381f)
                quadTo(232f, 297f, 299f, 232.5f)
                quadTo(366f, 168f, 451f, 168f)
                quadTo(475f, 168f, 493f, 181.5f)
                quadTo(511f, 195f, 511f, 218f)
                lineTo(511f, 512f)
                lineTo(594f, 429f)
                lineTo(637f, 472f)
                lineTo(481f, 628f)
                lineTo(325f, 472f)
                lineTo(368f, 429f)
                lineTo(451f, 512f)
                lineTo(451f, 223f)
                quadTo(365f, 234f, 316f, 298.5f)
                quadTo(267f, 363f, 267f, 438f)
                lineTo(248f, 438f)
                quadTo(187f, 438f, 143.5f, 481f)
                quadTo(100f, 524f, 100f, 589f)
                quadTo(100f, 654f, 145f, 697f)
                quadTo(190f, 740f, 251f, 740f)
                lineTo(751f, 740f)
                quadTo(796f, 740f, 828f, 708f)
                quadTo(860f, 676f, 860f, 631f)
                quadTo(860f, 586f, 828f, 554f)
                quadTo(796f, 522f, 751f, 522f)
                lineTo(688f, 522f)
                lineTo(688f, 438f)
                quadTo(688f, 370f, 655f, 320.5f)
                quadTo(622f, 271f, 570f, 242f)
                lineTo(570f, 177f)
                quadTo(651f, 206f, 699.5f, 278f)
                quadTo(748f, 350f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(820f, 460f, 870f, 508f)
                quadTo(920f, 556f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(251f, 800f)
                close()
                moveTo(480f, 453f)
                close()
            }
        }.build()
        return _CloudDownload!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDownload: ImageVector? = null
