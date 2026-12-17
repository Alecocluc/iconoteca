package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Dialogs: ImageVector
    get() {
        if (_Dialogs != null) {
            return _Dialogs!!
        }
        _Dialogs = ImageVector.Builder(
            name = "Dialogs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(294f, 696f)
                lineTo(666f, 696f)
                quadTo(679f, 696f, 687.5f, 687.5f)
                quadTo(696f, 679f, 696f, 666f)
                lineTo(696f, 294f)
                quadTo(696f, 281f, 687.5f, 272.5f)
                quadTo(679f, 264f, 666f, 264f)
                lineTo(294f, 264f)
                quadTo(281f, 264f, 272.5f, 272.5f)
                quadTo(264f, 281f, 264f, 294f)
                lineTo(264f, 666f)
                quadTo(264f, 679f, 272.5f, 687.5f)
                quadTo(281f, 696f, 294f, 696f)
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
        return _Dialogs!!
    }

@Suppress("ObjectPropertyName")
private var _Dialogs: ImageVector? = null
