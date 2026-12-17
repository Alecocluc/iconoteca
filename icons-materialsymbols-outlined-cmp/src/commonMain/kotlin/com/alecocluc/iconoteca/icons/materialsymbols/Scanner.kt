package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Scanner: ImageVector
    get() {
        if (_Scanner != null) {
            return _Scanner!!
        }
        _Scanner = ImageVector.Builder(
            name = "Scanner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(751f, 500f)
                lineTo(146f, 260f)
                lineTo(168f, 200f)
                lineTo(783f, 444f)
                quadTo(815f, 457f, 827.5f, 478f)
                quadTo(840f, 499f, 840f, 535f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 782f)
                quadTo(120f, 764f, 120f, 740f)
                lineTo(120f, 560f)
                quadTo(120f, 536f, 138f, 518f)
                quadTo(156f, 500f, 180f, 500f)
                lineTo(751f, 500f)
                close()
                moveTo(780f, 740f)
                lineTo(780f, 560f)
                lineTo(180f, 560f)
                lineTo(180f, 740f)
                lineTo(780f, 740f)
                close()
                moveTo(380f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 680f)
                close()
                moveTo(291.5f, 671.32f)
                quadTo(300f, 662.65f, 300f, 649.82f)
                quadTo(300f, 637f, 291.32f, 628.5f)
                quadTo(282.65f, 620f, 269.82f, 620f)
                quadTo(257f, 620f, 248.5f, 628.68f)
                quadTo(240f, 637.35f, 240f, 650.18f)
                quadTo(240f, 663f, 248.68f, 671.5f)
                quadTo(257.35f, 680f, 270.18f, 680f)
                quadTo(283f, 680f, 291.5f, 671.32f)
                close()
                moveTo(180f, 740f)
                lineTo(180f, 560f)
                lineTo(180f, 740f)
                close()
            }
        }.build()
        return _Scanner!!
    }

@Suppress("ObjectPropertyName")
private var _Scanner: ImageVector? = null
