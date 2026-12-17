package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CombineColumns: ImageVector
    get() {
        if (_CombineColumns != null) {
            return _CombineColumns!!
        }
        _CombineColumns = ImageVector.Builder(
            name = "CombineColumns",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 590f)
                lineTo(450f, 510f)
                lineTo(370f, 510f)
                lineTo(370f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 450f)
                lineTo(590f, 450f)
                lineTo(590f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 590f)
                lineTo(450f, 590f)
                close()
                moveTo(370f, 480f)
                close()
                moveTo(590f, 480f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(390f, 120f)
                quadTo(414f, 120f, 432f, 138f)
                quadTo(450f, 156f, 450f, 180f)
                lineTo(450f, 313f)
                lineTo(390f, 313f)
                lineTo(390f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 647f)
                lineTo(450f, 647f)
                lineTo(450f, 780f)
                quadTo(450f, 804f, 432f, 822f)
                quadTo(414f, 840f, 390f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(570f, 840f)
                quadTo(546f, 840f, 528f, 822f)
                quadTo(510f, 804f, 510f, 780f)
                lineTo(510f, 647f)
                lineTo(570f, 647f)
                lineTo(570f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(570f, 180f)
                lineTo(570f, 313f)
                lineTo(510f, 313f)
                lineTo(510f, 180f)
                quadTo(510f, 156f, 528f, 138f)
                quadTo(546f, 120f, 570f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(570f, 840f)
                close()
            }
        }.build()
        return _CombineColumns!!
    }

@Suppress("ObjectPropertyName")
private var _CombineColumns: ImageVector? = null
