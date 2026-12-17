package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Piano: ImageVector
    get() {
        if (_Piano != null) {
            return _Piano!!
        }
        _Piano = ImageVector.Builder(
            name = "Piano",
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
                lineTo(120f, 180f)
                quadTo(120f, 157f, 138f, 138.5f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(803f, 120f, 821.5f, 138.5f)
                quadTo(840f, 157f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 821.5f, 822f)
                quadTo(803f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(337f, 780f)
                lineTo(337f, 570f)
                lineTo(317f, 570f)
                quadTo(304.25f, 570f, 295.63f, 561.37f)
                quadTo(287f, 552.75f, 287f, 540f)
                lineTo(287f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(623f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(673f, 180f)
                lineTo(673f, 540f)
                quadTo(673f, 552.75f, 664.38f, 561.37f)
                quadTo(655.75f, 570f, 643f, 570f)
                lineTo(623f, 570f)
                lineTo(623f, 780f)
                close()
                moveTo(377f, 780f)
                lineTo(583f, 780f)
                lineTo(583f, 570f)
                lineTo(563f, 570f)
                quadTo(550.25f, 570f, 541.63f, 561.37f)
                quadTo(533f, 552.75f, 533f, 540f)
                lineTo(533f, 180f)
                lineTo(427f, 180f)
                lineTo(427f, 540f)
                quadTo(427f, 552.75f, 418.38f, 561.37f)
                quadTo(409.75f, 570f, 397f, 570f)
                lineTo(377f, 570f)
                lineTo(377f, 780f)
                close()
            }
        }.build()
        return _Piano!!
    }

@Suppress("ObjectPropertyName")
private var _Piano: ImageVector? = null
