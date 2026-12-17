package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Science: ImageVector
    get() {
        if (_Science != null) {
            return _Science!!
        }
        _Science = ImageVector.Builder(
            name = "Science",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 840f)
                quadTo(130f, 840f, 112.5f, 801f)
                quadTo(95f, 762f, 124f, 730f)
                lineTo(372f, 450f)
                lineTo(372f, 180f)
                lineTo(290f, 180f)
                lineTo(290f, 120f)
                lineTo(670f, 120f)
                lineTo(670f, 180f)
                lineTo(588f, 180f)
                lineTo(588f, 450f)
                lineTo(836f, 730f)
                quadTo(865f, 762f, 847.5f, 801f)
                quadTo(830f, 840f, 788f, 840f)
                lineTo(172f, 840f)
                close()
                moveTo(160f, 780f)
                lineTo(800f, 780f)
                lineTo(528f, 472f)
                lineTo(528f, 180f)
                lineTo(432f, 180f)
                lineTo(432f, 472f)
                lineTo(160f, 780f)
                close()
                moveTo(478f, 480f)
                close()
            }
        }.build()
        return _Science!!
    }

@Suppress("ObjectPropertyName")
private var _Science: ImageVector? = null
