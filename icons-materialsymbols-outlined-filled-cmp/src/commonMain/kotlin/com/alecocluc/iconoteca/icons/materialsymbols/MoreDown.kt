package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoreDown: ImageVector
    get() {
        if (_MoreDown != null) {
            return _MoreDown!!
        }
        _MoreDown = ImageVector.Builder(
            name = "MoreDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 760f)
                lineTo(200f, 320f)
                lineTo(260f, 320f)
                lineTo(260f, 700f)
                lineTo(640f, 700f)
                lineTo(640f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(400f, 560f)
                lineTo(400f, 120f)
                lineTo(460f, 120f)
                lineTo(460f, 500f)
                lineTo(840f, 500f)
                lineTo(840f, 560f)
                lineTo(400f, 560f)
                close()
            }
        }.build()
        return _MoreDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoreDown: ImageVector? = null
