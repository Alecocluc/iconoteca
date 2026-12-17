package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.IndeterminateCheckBox: ImageVector
    get() {
        if (_IndeterminateCheckBox != null) {
            return _IndeterminateCheckBox!!
        }
        _IndeterminateCheckBox = ImageVector.Builder(
            name = "IndeterminateCheckBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 508f)
                lineTo(681f, 508f)
                quadTo(694f, 508f, 702.5f, 499.5f)
                quadTo(711f, 491f, 711f, 478f)
                quadTo(711f, 465f, 702.5f, 456.5f)
                quadTo(694f, 448f, 681f, 448f)
                lineTo(280f, 448f)
                quadTo(267f, 448f, 258.5f, 456.5f)
                quadTo(250f, 465f, 250f, 478f)
                quadTo(250f, 491f, 258.5f, 499.5f)
                quadTo(267f, 508f, 280f, 508f)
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
            }
        }.build()
        return _IndeterminateCheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _IndeterminateCheckBox: ImageVector? = null
