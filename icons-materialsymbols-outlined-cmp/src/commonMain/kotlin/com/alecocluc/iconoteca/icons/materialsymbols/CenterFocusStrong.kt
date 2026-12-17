package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CenterFocusStrong: ImageVector
    get() {
        if (_CenterFocusStrong != null) {
            return _CenterFocusStrong!!
        }
        _CenterFocusStrong = ImageVector.Builder(
            name = "CenterFocusStrong",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 608f)
                lineTo(180f, 608f)
                lineTo(180f, 780f)
                lineTo(352f, 780f)
                lineTo(352f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(608f, 840f)
                lineTo(608f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 608f)
                lineTo(840f, 608f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(608f, 840f)
                close()
                moveTo(120f, 352f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(352f, 120f)
                lineTo(352f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 352f)
                lineTo(120f, 352f)
                close()
                moveTo(780f, 352f)
                lineTo(780f, 180f)
                lineTo(608f, 180f)
                lineTo(608f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 352f)
                lineTo(780f, 352f)
                close()
                moveTo(347.5f, 612.5f)
                quadTo(293f, 558f, 293f, 480f)
                quadTo(293f, 402f, 347.5f, 347.5f)
                quadTo(402f, 293f, 480f, 293f)
                quadTo(558f, 293f, 612.5f, 347.5f)
                quadTo(667f, 402f, 667f, 480f)
                quadTo(667f, 558f, 612.5f, 612.5f)
                quadTo(558f, 667f, 480f, 667f)
                quadTo(402f, 667f, 347.5f, 612.5f)
                close()
                moveTo(570.5f, 570.5f)
                quadTo(607f, 534f, 607f, 480f)
                quadTo(607f, 426f, 570.5f, 389.5f)
                quadTo(534f, 353f, 480f, 353f)
                quadTo(426f, 353f, 389.5f, 389.5f)
                quadTo(353f, 426f, 353f, 480f)
                quadTo(353f, 534f, 389.5f, 570.5f)
                quadTo(426f, 607f, 480f, 607f)
                quadTo(534f, 607f, 570.5f, 570.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _CenterFocusStrong!!
    }

@Suppress("ObjectPropertyName")
private var _CenterFocusStrong: ImageVector? = null
