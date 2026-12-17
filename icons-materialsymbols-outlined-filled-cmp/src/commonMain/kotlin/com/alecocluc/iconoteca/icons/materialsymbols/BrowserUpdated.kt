package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BrowserUpdated: ImageVector
    get() {
        if (_BrowserUpdated != null) {
            return _BrowserUpdated!!
        }
        _BrowserUpdated = ImageVector.Builder(
            name = "BrowserUpdated",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 840f)
                lineTo(260f, 767f)
                lineTo(307f, 720f)
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(537f, 120f)
                lineTo(537f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 521f)
                lineTo(880f, 521f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(652f, 720f)
                lineTo(700f, 767f)
                lineTo(700f, 840f)
                lineTo(260f, 840f)
                close()
                moveTo(627f, 614f)
                lineTo(434f, 421f)
                lineTo(476f, 379f)
                lineTo(597f, 499f)
                lineTo(597f, 120f)
                lineTo(657f, 120f)
                lineTo(657f, 499f)
                lineTo(778f, 379f)
                lineTo(820f, 421f)
                lineTo(627f, 614f)
                close()
            }
        }.build()
        return _BrowserUpdated!!
    }

@Suppress("ObjectPropertyName")
private var _BrowserUpdated: ImageVector? = null
