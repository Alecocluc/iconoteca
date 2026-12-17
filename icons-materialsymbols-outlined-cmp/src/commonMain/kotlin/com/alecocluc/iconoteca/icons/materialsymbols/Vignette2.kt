package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Vignette2: ImageVector
    get() {
        if (_Vignette2 != null) {
            return _Vignette2!!
        }
        _Vignette2 = ImageVector.Builder(
            name = "Vignette2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(650f, 650f)
                quadTo(720f, 580f, 720f, 480f)
                quadTo(720f, 380f, 650f, 310f)
                quadTo(580f, 240f, 480f, 240f)
                quadTo(380f, 240f, 310f, 310f)
                quadTo(240f, 380f, 240f, 480f)
                quadTo(240f, 580f, 310f, 650f)
                quadTo(380f, 720f, 480f, 720f)
                quadTo(580f, 720f, 650f, 650f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
                moveTo(352f, 607.5f)
                quadTo(300f, 555f, 300f, 480f)
                quadTo(300f, 405f, 352f, 352.5f)
                quadTo(404f, 300f, 479f, 300f)
                quadTo(554f, 300f, 606.5f, 352.5f)
                quadTo(659f, 405f, 659f, 480f)
                quadTo(659f, 555f, 606.5f, 607.5f)
                quadTo(554f, 660f, 479f, 660f)
                quadTo(404f, 660f, 352f, 607.5f)
                close()
            }
        }.build()
        return _Vignette2!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette2: ImageVector? = null
