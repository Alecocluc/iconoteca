package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Bluetooth: ImageVector
    get() {
        if (_Bluetooth != null) {
            return _Bluetooth!!
        }
        _Bluetooth = ImageVector.Builder(
            name = "Bluetooth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 866f)
                lineTo(450f, 552f)
                lineTo(256f, 746f)
                lineTo(214f, 704f)
                lineTo(438f, 480f)
                lineTo(214f, 256f)
                lineTo(256f, 214f)
                lineTo(450f, 408f)
                lineTo(450f, 94f)
                lineTo(480f, 94f)
                lineTo(694f, 308f)
                lineTo(522f, 480f)
                lineTo(694f, 652f)
                lineTo(480f, 866f)
                lineTo(450f, 866f)
                close()
                moveTo(510f, 408f)
                lineTo(610f, 308f)
                lineTo(510f, 210f)
                lineTo(510f, 408f)
                close()
                moveTo(510f, 750f)
                lineTo(610f, 652f)
                lineTo(510f, 552f)
                lineTo(510f, 750f)
                close()
            }
        }.build()
        return _Bluetooth!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth: ImageVector? = null
