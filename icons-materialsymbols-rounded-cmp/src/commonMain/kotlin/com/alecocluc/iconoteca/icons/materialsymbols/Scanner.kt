package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Scanner: ImageVector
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
                quadTo(162.73f, 266.33f, 157.37f, 254.67f)
                quadTo(152f, 243f, 157f, 230.5f)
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
                moveTo(780f, 740f)
                lineTo(780f, 560f)
                lineTo(180f, 560f)
                lineTo(180f, 740f)
                lineTo(780f, 740f)
                close()
                moveTo(410f, 680f)
                lineTo(690f, 680f)
                quadTo(702.75f, 680f, 711.38f, 671.32f)
                quadTo(720f, 662.65f, 720f, 649.82f)
                quadTo(720f, 637f, 711.38f, 628.5f)
                quadTo(702.75f, 620f, 690f, 620f)
                lineTo(410f, 620f)
                quadTo(397.25f, 620f, 388.63f, 628.68f)
                quadTo(380f, 637.35f, 380f, 650.18f)
                quadTo(380f, 663f, 388.63f, 671.5f)
                quadTo(397.25f, 680f, 410f, 680f)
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
