package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TransitEnterexit: ImageVector
    get() {
        if (_TransitEnterexit != null) {
            return _TransitEnterexit!!
        }
        _TransitEnterexit = ImageVector.Builder(
            name = "TransitEnterexit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(409f, 625f)
                lineTo(594f, 625f)
                quadTo(613.58f, 625f, 627.29f, 638.71f)
                quadTo(641f, 652.42f, 641f, 672f)
                quadTo(641f, 692f, 627.29f, 706f)
                quadTo(613.58f, 720f, 594f, 720f)
                lineTo(270f, 720f)
                quadTo(257.25f, 720f, 248.63f, 711.37f)
                quadTo(240f, 702.75f, 240f, 690f)
                lineTo(240f, 366f)
                quadTo(240f, 346.42f, 254f, 332.71f)
                quadTo(268f, 319f, 288f, 319f)
                quadTo(308f, 319f, 321.5f, 332.71f)
                quadTo(335f, 346.42f, 335f, 366f)
                lineTo(335f, 551f)
                lineTo(610f, 276f)
                quadTo(625.17f, 261f, 647.09f, 261f)
                quadTo(669f, 261f, 684f, 276.14f)
                quadTo(699f, 291.27f, 699f, 313.14f)
                quadTo(699f, 335f, 684f, 350f)
                lineTo(409f, 625f)
                close()
            }
        }.build()
        return _TransitEnterexit!!
    }

@Suppress("ObjectPropertyName")
private var _TransitEnterexit: ImageVector? = null
