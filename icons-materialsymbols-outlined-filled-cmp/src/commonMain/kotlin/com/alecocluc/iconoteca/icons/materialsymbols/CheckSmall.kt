package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CheckSmall: ImageVector
    get() {
        if (_CheckSmall != null) {
            return _CheckSmall!!
        }
        _CheckSmall = ImageVector.Builder(
            name = "CheckSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 642f)
                lineTo(247f, 489f)
                lineTo(289f, 447f)
                lineTo(400f, 558f)
                lineTo(671f, 287f)
                lineTo(713f, 329f)
                lineTo(400f, 642f)
                close()
            }
        }.build()
        return _CheckSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSmall: ImageVector? = null
