package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ViewDay: ImageVector
    get() {
        if (_ViewDay != null) {
            return _ViewDay!!
        }
        _ViewDay = ImageVector.Builder(
            name = "ViewDay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(149f, 800f)
                quadTo(137f, 800f, 128.5f, 791f)
                quadTo(120f, 782f, 120f, 769.5f)
                quadTo(120f, 757f, 128.63f, 748.5f)
                quadTo(137.25f, 740f, 150f, 740f)
                lineTo(811f, 740f)
                quadTo(823f, 740f, 831.5f, 749f)
                quadTo(840f, 758f, 840f, 770.5f)
                quadTo(840f, 783f, 831.38f, 791.5f)
                quadTo(822.75f, 800f, 810f, 800f)
                lineTo(149f, 800f)
                close()
                moveTo(149f, 220f)
                quadTo(137f, 220f, 128.5f, 211f)
                quadTo(120f, 202f, 120f, 189.5f)
                quadTo(120f, 177f, 128.63f, 168.5f)
                quadTo(137.25f, 160f, 150f, 160f)
                lineTo(811f, 160f)
                quadTo(823f, 160f, 831.5f, 169f)
                quadTo(840f, 178f, 840f, 190.5f)
                quadTo(840f, 203f, 831.38f, 211.5f)
                quadTo(822.75f, 220f, 810f, 220f)
                lineTo(149f, 220f)
                close()
                moveTo(180f, 629f)
                quadTo(155.25f, 629f, 137.63f, 611.37f)
                quadTo(120f, 593.75f, 120f, 569f)
                lineTo(120f, 391f)
                quadTo(120f, 366.25f, 137.63f, 348.62f)
                quadTo(155.25f, 331f, 180f, 331f)
                lineTo(780f, 331f)
                quadTo(804.75f, 331f, 822.38f, 348.62f)
                quadTo(840f, 366.25f, 840f, 391f)
                lineTo(840f, 569f)
                quadTo(840f, 593.75f, 822.38f, 611.37f)
                quadTo(804.75f, 629f, 780f, 629f)
                lineTo(180f, 629f)
                close()
                moveTo(180f, 569f)
                lineTo(780f, 569f)
                lineTo(780f, 391f)
                lineTo(180f, 391f)
                lineTo(180f, 569f)
                close()
                moveTo(180f, 391f)
                lineTo(180f, 569f)
                lineTo(180f, 391f)
                close()
            }
        }.build()
        return _ViewDay!!
    }

@Suppress("ObjectPropertyName")
private var _ViewDay: ImageVector? = null
