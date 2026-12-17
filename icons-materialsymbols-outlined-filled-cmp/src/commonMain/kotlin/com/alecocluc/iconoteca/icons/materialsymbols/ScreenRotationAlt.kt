package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ScreenRotationAlt: ImageVector
    get() {
        if (_ScreenRotationAlt != null) {
            return _ScreenRotationAlt!!
        }
        _ScreenRotationAlt = ImageVector.Builder(
            name = "ScreenRotationAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(501f, 870f)
                lineTo(128f, 498f)
                lineTo(214f, 498f)
                lineTo(544f, 828f)
                lineTo(790f, 582f)
                lineTo(652f, 582f)
                lineTo(652f, 522f)
                lineTo(892f, 522f)
                lineTo(892f, 762f)
                lineTo(832f, 762f)
                lineTo(832f, 624f)
                lineTo(586f, 870f)
                quadTo(568.62f, 887f, 543.31f, 887f)
                quadTo(518f, 887f, 501f, 870f)
                close()
                moveTo(68f, 438f)
                lineTo(68f, 198f)
                lineTo(128f, 198f)
                lineTo(128f, 336f)
                lineTo(374f, 90f)
                quadTo(391.38f, 73f, 416.69f, 73f)
                quadTo(442f, 73f, 459f, 90f)
                lineTo(832f, 462f)
                lineTo(746f, 462f)
                lineTo(416f, 132f)
                lineTo(170f, 378f)
                lineTo(308f, 378f)
                lineTo(308f, 438f)
                lineTo(68f, 438f)
                close()
            }
        }.build()
        return _ScreenRotationAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenRotationAlt: ImageVector? = null
