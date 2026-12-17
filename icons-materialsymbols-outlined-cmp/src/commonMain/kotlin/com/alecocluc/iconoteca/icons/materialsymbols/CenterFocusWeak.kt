package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CenterFocusWeak: ImageVector
    get() {
        if (_CenterFocusWeak != null) {
            return _CenterFocusWeak!!
        }
        _CenterFocusWeak = ImageVector.Builder(
            name = "CenterFocusWeak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(377f, 583f)
                quadTo(337f, 543f, 337f, 480f)
                quadTo(337f, 417f, 377f, 377f)
                quadTo(417f, 337f, 480f, 337f)
                quadTo(543f, 337f, 583f, 377f)
                quadTo(623f, 417f, 623f, 480f)
                quadTo(623f, 543f, 583f, 583f)
                quadTo(543f, 623f, 480f, 623f)
                quadTo(417f, 623f, 377f, 583f)
                close()
                moveTo(539f, 539f)
                quadTo(563f, 515f, 563f, 480f)
                quadTo(563f, 445f, 539f, 421f)
                quadTo(515f, 397f, 480f, 397f)
                quadTo(445f, 397f, 421f, 421f)
                quadTo(397f, 445f, 397f, 480f)
                quadTo(397f, 515f, 421f, 539f)
                quadTo(445f, 563f, 480f, 563f)
                quadTo(515f, 563f, 539f, 539f)
                close()
                moveTo(480f, 480f)
                close()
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
            }
        }.build()
        return _CenterFocusWeak!!
    }

@Suppress("ObjectPropertyName")
private var _CenterFocusWeak: ImageVector? = null
