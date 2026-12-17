package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.IndeterminateCheckBox: ImageVector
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
                quadTo(693.75f, 508f, 702.38f, 499.32f)
                quadTo(711f, 490.65f, 711f, 477.82f)
                quadTo(711f, 465f, 702.38f, 456.5f)
                quadTo(693.75f, 448f, 681f, 448f)
                lineTo(280f, 448f)
                quadTo(267.25f, 448f, 258.63f, 456.68f)
                quadTo(250f, 465.35f, 250f, 478.18f)
                quadTo(250f, 491f, 258.63f, 499.5f)
                quadTo(267.25f, 508f, 280f, 508f)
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
        return _IndeterminateCheckBox!!
    }

@Suppress("ObjectPropertyName")
private var _IndeterminateCheckBox: ImageVector? = null
