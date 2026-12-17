package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TableConvert: ImageVector
    get() {
        if (_TableConvert != null) {
            return _TableConvert!!
        }
        _TableConvert = ImageVector.Builder(
            name = "TableConvert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 840f)
                lineTo(440f, 340f)
                lineTo(120f, 340f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(440f, 840f)
                close()
                moveTo(500f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 590f)
                lineTo(500f, 590f)
                lineTo(500f, 780f)
                close()
                moveTo(500f, 530f)
                lineTo(780f, 530f)
                lineTo(780f, 340f)
                lineTo(500f, 340f)
                lineTo(500f, 530f)
                close()
                moveTo(180f, 280f)
                lineTo(780f, 280f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 280f)
                close()
                moveTo(295f, 480f)
                quadTo(307.75f, 480f, 316.38f, 488.68f)
                quadTo(325f, 497.35f, 325f, 510.18f)
                quadTo(325f, 523f, 316.38f, 531.5f)
                quadTo(307.75f, 540f, 295f, 540f)
                quadTo(245f, 540f, 210f, 574.91f)
                quadTo(175f, 609.82f, 175f, 660f)
                quadTo(175f, 706f, 205f, 740f)
                quadTo(235f, 774f, 280f, 779f)
                lineTo(280f, 690f)
                quadTo(280f, 677.25f, 288.68f, 668.62f)
                quadTo(297.35f, 660f, 310.18f, 660f)
                quadTo(323f, 660f, 331.5f, 668.62f)
                quadTo(340f, 677.25f, 340f, 690f)
                lineTo(340f, 850f)
                quadTo(340f, 862.75f, 331.38f, 871.37f)
                quadTo(322.75f, 880f, 310f, 880f)
                lineTo(150f, 880f)
                quadTo(137.25f, 880f, 128.63f, 871.32f)
                quadTo(120f, 862.65f, 120f, 849.82f)
                quadTo(120f, 837f, 128.63f, 828.5f)
                quadTo(137.25f, 820f, 150f, 820f)
                lineTo(214f, 820f)
                quadTo(169f, 798f, 142f, 755.5f)
                quadTo(115f, 713f, 115f, 660f)
                quadTo(115f, 585.16f, 167.58f, 532.58f)
                quadTo(220.16f, 480f, 295f, 480f)
                close()
            }
        }.build()
        return _TableConvert!!
    }

@Suppress("ObjectPropertyName")
private var _TableConvert: ImageVector? = null
