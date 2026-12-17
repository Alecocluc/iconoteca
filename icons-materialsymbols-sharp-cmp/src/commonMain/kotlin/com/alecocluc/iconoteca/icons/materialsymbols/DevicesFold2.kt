package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DevicesFold2: ImageVector
    get() {
        if (_DevicesFold2 != null) {
            return _DevicesFold2!!
        }
        _DevicesFold2 = ImageVector.Builder(
            name = "DevicesFold2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 840f)
                lineTo(200f, 120f)
                lineTo(758f, 120f)
                lineTo(914f, 510f)
                lineTo(756f, 510f)
                lineTo(756f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(363f, 450f)
                lineTo(826f, 450f)
                lineTo(717f, 180f)
                lineTo(255f, 180f)
                lineTo(363f, 450f)
                close()
                moveTo(260f, 780f)
                lineTo(696f, 780f)
                lineTo(696f, 510f)
                lineTo(323f, 510f)
                lineTo(260f, 353f)
                lineTo(260f, 780f)
                close()
                moveTo(541f, 315f)
                close()
            }
        }.build()
        return _DevicesFold2!!
    }

@Suppress("ObjectPropertyName")
private var _DevicesFold2: ImageVector? = null
