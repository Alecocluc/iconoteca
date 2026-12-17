package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ThumbUp: ImageVector
    get() {
        if (_ThumbUp != null) {
            return _ThumbUp!!
        }
        _ThumbUp = ImageVector.Builder(
            name = "ThumbUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254f, 840f)
                lineTo(254f, 328f)
                lineTo(532f, 40f)
                lineTo(590f, 85f)
                lineTo(538f, 328f)
                lineTo(920f, 328f)
                lineTo(920f, 498f)
                lineTo(772f, 840f)
                lineTo(254f, 840f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 328f)
                lineTo(194f, 328f)
                lineTo(194f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _ThumbUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbUp: ImageVector? = null
