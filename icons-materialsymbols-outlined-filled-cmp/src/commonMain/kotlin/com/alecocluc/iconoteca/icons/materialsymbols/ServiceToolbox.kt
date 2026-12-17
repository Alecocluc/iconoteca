package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ServiceToolbox: ImageVector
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
                moveTo(140f, 800f)
                quadTo(115.25f, 800f, 97.63f, 782.37f)
                quadTo(80f, 764.75f, 80f, 740f)
                lineTo(80f, 551f)
                lineTo(284f, 551f)
                lineTo(284f, 597f)
                lineTo(344f, 597f)
                lineTo(344f, 551f)
                lineTo(616f, 551f)
                lineTo(616f, 597f)
                lineTo(676f, 597f)
                lineTo(676f, 551f)
                lineTo(880f, 551f)
                lineTo(880f, 740f)
                quadTo(880f, 764.75f, 862.38f, 782.37f)
                quadTo(844.75f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(91f, 491f)
                lineTo(184f, 265f)
                quadTo(193f, 250f, 207.92f, 240.5f)
                quadTo(222.84f, 231f, 240f, 231f)
                lineTo(304f, 231f)
                lineTo(304f, 180f)
                quadTo(304f, 155.25f, 321.63f, 137.62f)
                quadTo(339.25f, 120f, 364f, 120f)
                lineTo(595f, 120f)
                quadTo(619.75f, 120f, 637.38f, 137.62f)
                quadTo(655f, 155.25f, 655f, 180f)
                lineTo(655f, 231f)
                lineTo(719f, 231f)
                quadTo(736.16f, 231f, 751.08f, 240.5f)
                quadTo(766f, 250f, 775f, 265f)
                lineTo(869f, 491f)
                lineTo(676f, 491f)
                lineTo(676f, 445f)
                lineTo(616f, 445f)
                lineTo(616f, 491f)
                lineTo(344f, 491f)
                lineTo(344f, 445f)
                lineTo(284f, 445f)
                lineTo(284f, 491f)
                lineTo(91f, 491f)
                close()
                moveTo(364f, 231f)
                lineTo(595f, 231f)
                lineTo(595f, 180f)
                lineTo(364f, 180f)
                lineTo(364f, 231f)
                close()
            }
        }.build()
        return _ServiceToolbox!!
    }

@Suppress("ObjectPropertyName")
private var _ServiceToolbox: ImageVector? = null
