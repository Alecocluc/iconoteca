package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ChartData: ImageVector
    get() {
        if (_ChartData != null) {
            return _ChartData!!
        }
        _ChartData = ImageVector.Builder(
            name = "ChartData",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296f, 626f)
                lineTo(418f, 504f)
                lineTo(498f, 584f)
                lineTo(650f, 433f)
                lineTo(650f, 510f)
                lineTo(710f, 510f)
                lineTo(710f, 330f)
                lineTo(530f, 330f)
                lineTo(530f, 390f)
                lineTo(607f, 390f)
                lineTo(498f, 499f)
                lineTo(418f, 419f)
                lineTo(254f, 584f)
                lineTo(296f, 626f)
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
            }
        }.build()
        return _ChartData!!
    }

@Suppress("ObjectPropertyName")
private var _ChartData: ImageVector? = null
