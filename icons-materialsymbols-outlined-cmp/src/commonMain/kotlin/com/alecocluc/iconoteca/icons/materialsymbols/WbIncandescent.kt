package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WbIncandescent: ImageVector
    get() {
        if (_WbIncandescent != null) {
            return _WbIncandescent!!
        }
        _WbIncandescent = ImageVector.Builder(
            name = "WbIncandescent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 762f)
                lineTo(510f, 762f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(198f, 450f)
                lineTo(198f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(762f, 510f)
                lineTo(762f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(762f, 510f)
                close()
                moveTo(739f, 782f)
                lineTo(657f, 700f)
                lineTo(700f, 657f)
                lineTo(782f, 739f)
                lineTo(739f, 782f)
                close()
                moveTo(221f, 782f)
                lineTo(178f, 739f)
                lineTo(260f, 657f)
                lineTo(303f, 700f)
                lineTo(221f, 782f)
                close()
                moveTo(351.5f, 608.5f)
                quadTo(298f, 555f, 298f, 480f)
                quadTo(298f, 431f, 319f, 392f)
                quadTo(340f, 353f, 378f, 328f)
                lineTo(378f, 120f)
                lineTo(582f, 120f)
                lineTo(582f, 328f)
                quadTo(620f, 353f, 641f, 392f)
                quadTo(662f, 431f, 662f, 480f)
                quadTo(662f, 555f, 608.5f, 608.5f)
                quadTo(555f, 662f, 480f, 662f)
                quadTo(405f, 662f, 351.5f, 608.5f)
                close()
                moveTo(438f, 307f)
                quadTo(449f, 304f, 459f, 302.5f)
                quadTo(469f, 301f, 480f, 301f)
                quadTo(491f, 301f, 501f, 302.5f)
                quadTo(511f, 304f, 522f, 307f)
                lineTo(522f, 180f)
                lineTo(438f, 180f)
                lineTo(438f, 307f)
                close()
                moveTo(480f, 602f)
                quadTo(531f, 602f, 566.5f, 566.5f)
                quadTo(602f, 531f, 602f, 480f)
                quadTo(602f, 429f, 566.5f, 393.5f)
                quadTo(531f, 358f, 480f, 358f)
                quadTo(429f, 358f, 393.5f, 393.5f)
                quadTo(358f, 429f, 358f, 480f)
                quadTo(358f, 531f, 393.5f, 566.5f)
                quadTo(429f, 602f, 480f, 602f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _WbIncandescent!!
    }

@Suppress("ObjectPropertyName")
private var _WbIncandescent: ImageVector? = null
