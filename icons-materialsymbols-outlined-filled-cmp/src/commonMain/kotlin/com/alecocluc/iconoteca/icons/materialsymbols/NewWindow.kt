package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NewWindow: ImageVector
    get() {
        if (_NewWindow != null) {
            return _NewWindow!!
        }
        _NewWindow = ImageVector.Builder(
            name = "NewWindow",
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
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(480f, 120f)
                lineTo(480f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 480f)
                lineTo(840f, 480f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(660f, 420f)
                lineTo(660f, 300f)
                lineTo(540f, 300f)
                lineTo(540f, 240f)
                lineTo(660f, 240f)
                lineTo(660f, 120f)
                lineTo(720f, 120f)
                lineTo(720f, 240f)
                lineTo(840f, 240f)
                lineTo(840f, 300f)
                lineTo(720f, 300f)
                lineTo(720f, 420f)
                lineTo(660f, 420f)
                close()
            }
        }.build()
        return _NewWindow!!
    }

@Suppress("ObjectPropertyName")
private var _NewWindow: ImageVector? = null
