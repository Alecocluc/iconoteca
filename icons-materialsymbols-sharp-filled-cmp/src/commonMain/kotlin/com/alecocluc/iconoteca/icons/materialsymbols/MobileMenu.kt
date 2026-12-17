package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MobileMenu: ImageVector
    get() {
        if (_MobileMenu != null) {
            return _MobileMenu!!
        }
        _MobileMenu = ImageVector.Builder(
            name = "MobileMenu",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(310f, 910f)
                quadTo(297f, 910f, 288.5f, 901.5f)
                quadTo(280f, 893f, 280f, 880f)
                quadTo(280f, 868f, 288.5f, 859f)
                quadTo(297f, 850f, 310f, 850f)
                quadTo(322f, 850f, 331f, 859f)
                quadTo(340f, 868f, 340f, 880f)
                quadTo(340f, 893f, 331f, 901.5f)
                quadTo(322f, 910f, 310f, 910f)
                close()
                moveTo(458.5f, 901.5f)
                quadTo(450f, 893f, 450f, 880f)
                quadTo(450f, 867f, 458.5f, 858.5f)
                quadTo(467f, 850f, 480f, 850f)
                quadTo(493f, 850f, 501.5f, 858.5f)
                quadTo(510f, 867f, 510f, 880f)
                quadTo(510f, 893f, 501.5f, 901.5f)
                quadTo(493f, 910f, 480f, 910f)
                quadTo(467f, 910f, 458.5f, 901.5f)
                close()
                moveTo(628.5f, 901.5f)
                quadTo(620f, 893f, 620f, 880f)
                quadTo(620f, 868f, 628.5f, 859f)
                quadTo(637f, 850f, 650f, 850f)
                quadTo(663f, 850f, 671.5f, 859f)
                quadTo(680f, 868f, 680f, 880f)
                quadTo(680f, 893f, 671.5f, 901.5f)
                quadTo(663f, 910f, 650f, 910f)
                quadTo(637f, 910f, 628.5f, 901.5f)
                close()
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(241f, 760f)
                lineTo(241f, 40f)
                lineTo(720f, 40f)
                lineTo(720f, 206f)
                lineTo(752f, 206f)
                lineTo(752f, 347f)
                lineTo(720f, 347f)
                lineTo(720f, 760f)
                lineTo(241f, 760f)
                close()
            }
        }.build()
        return _MobileMenu!!
    }

@Suppress("ObjectPropertyName")
private var _MobileMenu: ImageVector? = null
