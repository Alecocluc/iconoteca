package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LogoDev: ImageVector
    get() {
        if (_LogoDev != null) {
            return _LogoDev!!
        }
        _LogoDev = ImageVector.Builder(
            name = "LogoDev",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 603f)
                lineTo(316f, 603f)
                quadTo(336.65f, 603f, 351.33f, 588.33f)
                quadTo(366f, 573.65f, 366f, 553f)
                lineTo(366f, 407f)
                quadTo(366f, 386.35f, 351.33f, 371.67f)
                quadTo(336.65f, 357f, 316f, 357f)
                lineTo(216f, 357f)
                lineTo(216f, 603f)
                close()
                moveTo(266f, 553f)
                lineTo(266f, 407f)
                lineTo(316f, 407f)
                lineTo(316f, 553f)
                lineTo(266f, 553f)
                close()
                moveTo(432f, 603f)
                lineTo(534f, 603f)
                lineTo(534f, 553f)
                lineTo(452f, 553f)
                lineTo(452f, 501f)
                lineTo(504f, 501f)
                lineTo(504f, 458f)
                lineTo(452f, 458f)
                lineTo(452f, 407f)
                lineTo(534f, 407f)
                lineTo(534f, 357f)
                lineTo(432.47f, 357f)
                quadTo(419f, 357f, 410.5f, 365.5f)
                quadTo(402f, 374f, 402f, 387f)
                lineTo(402f, 572.6f)
                quadTo(402f, 586f, 410.5f, 594.5f)
                quadTo(419f, 603f, 432f, 603f)
                close()
                moveTo(687.61f, 593.5f)
                quadTo(698f, 585f, 702f, 572f)
                lineTo(768f, 357f)
                lineTo(716f, 357f)
                lineTo(663f, 527f)
                lineTo(610f, 357f)
                lineTo(558f, 357f)
                lineTo(624f, 572f)
                quadTo(628f, 585f, 638.39f, 593.5f)
                quadTo(648.78f, 602f, 663f, 602f)
                quadTo(677.22f, 602f, 687.61f, 593.5f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _LogoDev!!
    }

@Suppress("ObjectPropertyName")
private var _LogoDev: ImageVector? = null
