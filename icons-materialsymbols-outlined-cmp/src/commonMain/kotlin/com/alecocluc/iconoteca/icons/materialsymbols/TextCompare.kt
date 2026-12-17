package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TextCompare: ImageVector
    get() {
        if (_TextCompare != null) {
            return _TextCompare!!
        }
        _TextCompare = ImageVector.Builder(
            name = "TextCompare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(422f, 920f)
                lineTo(422f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(422f, 120f)
                lineTo(422f, 40f)
                lineTo(482f, 40f)
                lineTo(482f, 920f)
                lineTo(422f, 920f)
                close()
                moveTo(180f, 780f)
                lineTo(422f, 780f)
                lineTo(422f, 669f)
                lineTo(279f, 669f)
                lineTo(279f, 609f)
                lineTo(422f, 609f)
                lineTo(422f, 510f)
                lineTo(279f, 510f)
                lineTo(279f, 450f)
                lineTo(422f, 450f)
                lineTo(422f, 351f)
                lineTo(279f, 351f)
                lineTo(279f, 291f)
                lineTo(422f, 291f)
                lineTo(422f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(542f, 180f)
                lineTo(542f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(542f, 840f)
                lineTo(542f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(542f, 180f)
                close()
                moveTo(542f, 510f)
                lineTo(542f, 450f)
                lineTo(685f, 450f)
                lineTo(685f, 510f)
                lineTo(542f, 510f)
                close()
                moveTo(542f, 351f)
                lineTo(542f, 291f)
                lineTo(685f, 291f)
                lineTo(685f, 351f)
                lineTo(542f, 351f)
                close()
                moveTo(422f, 480f)
                close()
            }
        }.build()
        return _TextCompare!!
    }

@Suppress("ObjectPropertyName")
private var _TextCompare: ImageVector? = null
