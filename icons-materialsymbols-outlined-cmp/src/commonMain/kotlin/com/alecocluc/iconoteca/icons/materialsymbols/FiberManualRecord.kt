package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FiberManualRecord: ImageVector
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
                moveTo(478f, 482f)
                close()
                moveTo(281.5f, 678.5f)
                quadTo(200f, 597f, 200f, 480f)
                quadTo(200f, 363f, 281.5f, 281.5f)
                quadTo(363f, 200f, 480f, 200f)
                quadTo(597f, 200f, 678.5f, 281.5f)
                quadTo(760f, 363f, 760f, 480f)
                quadTo(760f, 597f, 678.5f, 678.5f)
                quadTo(597f, 760f, 480f, 760f)
                quadTo(363f, 760f, 281.5f, 678.5f)
                close()
                moveTo(636f, 636f)
                quadTo(700f, 572f, 700f, 480f)
                quadTo(700f, 388f, 636f, 324f)
                quadTo(572f, 260f, 480f, 260f)
                quadTo(388f, 260f, 324f, 324f)
                quadTo(260f, 388f, 260f, 480f)
                quadTo(260f, 572f, 324f, 636f)
                quadTo(388f, 700f, 480f, 700f)
                quadTo(572f, 700f, 636f, 636f)
                close()
            }
        }.build()
        return _FiberManualRecord!!
    }

@Suppress("ObjectPropertyName")
private var _FiberManualRecord: ImageVector? = null
