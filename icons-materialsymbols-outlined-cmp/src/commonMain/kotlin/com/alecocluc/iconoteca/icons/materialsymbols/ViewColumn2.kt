package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewColumn2: ImageVector
    get() {
        if (_ViewColumn2 != null) {
            return _ViewColumn2!!
        }
        _ViewColumn2 = ImageVector.Builder(
            name = "ViewColumn2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(570f, 840f)
                quadTo(546f, 840f, 528f, 822f)
                quadTo(510f, 804f, 510f, 780f)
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
                moveTo(570f, 180f)
                lineTo(570f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(570f, 180f)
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
                lineTo(450f, 780f)
                quadTo(450f, 804f, 432f, 822f)
                quadTo(414f, 840f, 390f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(780f, 180f)
                lineTo(570f, 180f)
                lineTo(780f, 180f)
                close()
                moveTo(390f, 180f)
                lineTo(180f, 180f)
                lineTo(390f, 180f)
                close()
            }
        }.build()
        return _ViewColumn2!!
    }

@Suppress("ObjectPropertyName")
private var _ViewColumn2: ImageVector? = null
