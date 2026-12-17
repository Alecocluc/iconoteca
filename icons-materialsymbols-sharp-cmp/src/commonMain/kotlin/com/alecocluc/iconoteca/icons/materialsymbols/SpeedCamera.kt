package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SpeedCamera: ImageVector
    get() {
        if (_SpeedCamera != null) {
            return _SpeedCamera!!
        }
        _SpeedCamera = ImageVector.Builder(
            name = "SpeedCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(715f, 592f)
                lineTo(647f, 553f)
                lineTo(772f, 460f)
                lineTo(840f, 499f)
                lineTo(715f, 592f)
                close()
                moveTo(518f, 493f)
                lineTo(648f, 397f)
                lineTo(333f, 219f)
                lineTo(258f, 346f)
                lineTo(518f, 493f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 740f)
                lineTo(370f, 740f)
                lineTo(370f, 478f)
                lineTo(175f, 368f)
                lineTo(311f, 139f)
                lineTo(757f, 391f)
                lineTo(522f, 564f)
                lineTo(430f, 512f)
                lineTo(430f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(453f, 356f)
                close()
            }
        }.build()
        return _SpeedCamera!!
    }

@Suppress("ObjectPropertyName")
private var _SpeedCamera: ImageVector? = null
