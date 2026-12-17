package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FiberManualRecord: ImageVector
    get() {
        if (_FiberManualRecord != null) {
            return _FiberManualRecord!!
        }
        _FiberManualRecord = ImageVector.Builder(
            name = "FiberManualRecord",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(282.5f, 677.5f)
                quadTo(200f, 595f, 200f, 480f)
                quadTo(200f, 365f, 282.5f, 282.5f)
                quadTo(365f, 200f, 480f, 200f)
                quadTo(595f, 200f, 677.5f, 282.5f)
                quadTo(760f, 365f, 760f, 480f)
                quadTo(760f, 595f, 677.5f, 677.5f)
                quadTo(595f, 760f, 480f, 760f)
                quadTo(365f, 760f, 282.5f, 677.5f)
                close()
            }
        }.build()
        return _FiberManualRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberManualRecord: ImageVector? = null
