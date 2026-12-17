package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Compare: ImageVector
    get() {
        if (_Compare != null) {
            return _Compare!!
        }
        _Compare = ImageVector.Builder(
            name = "Compare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(422f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(422f, 120f)
                lineTo(422f, 70f)
                quadTo(422f, 57f, 430.5f, 48.5f)
                quadTo(439f, 40f, 452f, 40f)
                quadTo(465f, 40f, 473.5f, 48.5f)
                quadTo(482f, 57f, 482f, 70f)
                lineTo(482f, 890f)
                quadTo(482f, 903f, 473.5f, 911.5f)
                quadTo(465f, 920f, 452f, 920f)
                quadTo(439f, 920f, 430.5f, 911.5f)
                quadTo(422f, 903f, 422f, 890f)
                lineTo(422f, 840f)
                close()
                moveTo(180f, 738f)
                lineTo(422f, 738f)
                lineTo(422f, 461f)
                lineTo(180f, 738f)
                close()
                moveTo(542f, 840f)
                lineTo(542f, 465f)
                lineTo(780f, 738f)
                lineTo(780f, 180f)
                lineTo(542f, 180f)
                lineTo(542f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(542f, 840f)
                close()
            }
        }.build()
        return _Compare!!
    }

@Suppress("ObjectPropertyName")
private var _Compare: ImageVector? = null
