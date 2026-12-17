package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Scanner: ImageVector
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
                lineTo(175f, 271f)
                quadTo(163f, 266f, 157.5f, 254.5f)
                quadTo(152f, 243f, 157f, 231f)
                quadTo(162f, 218f, 173.5f, 212.5f)
                quadTo(185f, 207f, 198f, 212f)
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
                moveTo(410f, 680f)
                lineTo(690f, 680f)
                quadTo(703f, 680f, 711.5f, 671.5f)
                quadTo(720f, 663f, 720f, 650f)
                quadTo(720f, 637f, 711.5f, 628.5f)
                quadTo(703f, 620f, 690f, 620f)
                lineTo(410f, 620f)
                quadTo(397f, 620f, 388.5f, 628.5f)
                quadTo(380f, 637f, 380f, 650f)
                quadTo(380f, 663f, 388.5f, 671.5f)
                quadTo(397f, 680f, 410f, 680f)
                close()
                moveTo(291.5f, 671.5f)
                quadTo(300f, 663f, 300f, 650f)
                quadTo(300f, 637f, 291.5f, 628.5f)
                quadTo(283f, 620f, 270f, 620f)
                quadTo(257f, 620f, 248.5f, 628.5f)
                quadTo(240f, 637f, 240f, 650f)
                quadTo(240f, 663f, 248.5f, 671.5f)
                quadTo(257f, 680f, 270f, 680f)
                quadTo(283f, 680f, 291.5f, 671.5f)
                close()
            }
        }.build()
        return _Scanner!!
    }

@Suppress("ObjectPropertyName")
private var _Scanner: ImageVector? = null
