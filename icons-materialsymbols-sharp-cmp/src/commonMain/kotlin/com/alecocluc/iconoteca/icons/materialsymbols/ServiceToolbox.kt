package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ServiceToolbox: ImageVector
    get() {
        if (_ServiceToolbox != null) {
            return _ServiceToolbox!!
        }
        _ServiceToolbox = ImageVector.Builder(
            name = "ServiceToolbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(303f, 231f)
                lineTo(303f, 120f)
                lineTo(655f, 120f)
                lineTo(655f, 231f)
                lineTo(760f, 231f)
                lineTo(880f, 516f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 516f)
                lineTo(198f, 231f)
                lineTo(303f, 231f)
                close()
                moveTo(363f, 231f)
                lineTo(595f, 231f)
                lineTo(595f, 180f)
                lineTo(363f, 180f)
                lineTo(363f, 231f)
                close()
                moveTo(284f, 491f)
                lineTo(284f, 445f)
                lineTo(344f, 445f)
                lineTo(344f, 491f)
                lineTo(616f, 491f)
                lineTo(616f, 445f)
                lineTo(676f, 445f)
                lineTo(676f, 491f)
                lineTo(803f, 491f)
                lineTo(720f, 291f)
                lineTo(240f, 291f)
                lineTo(157f, 491f)
                lineTo(284f, 491f)
                close()
                moveTo(284f, 551f)
                lineTo(140f, 551f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 551f)
                lineTo(676f, 551f)
                lineTo(676f, 597f)
                lineTo(616f, 597f)
                lineTo(616f, 551f)
                lineTo(344f, 551f)
                lineTo(344f, 597f)
                lineTo(284f, 597f)
                lineTo(284f, 551f)
                close()
                moveTo(480f, 521f)
                close()
                moveTo(480f, 491f)
                close()
                moveTo(480f, 551f)
                close()
            }
        }.build()
        return _ServiceToolbox!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceToolbox: ImageVector? = null
