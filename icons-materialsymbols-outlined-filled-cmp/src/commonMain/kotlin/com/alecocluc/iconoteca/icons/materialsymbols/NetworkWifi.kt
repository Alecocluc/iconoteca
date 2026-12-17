package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NetworkWifi: ImageVector
    get() {
        if (_NetworkWifi != null) {
            return _NetworkWifi!!
        }
        _NetworkWifi = ImageVector.Builder(
            name = "NetworkWifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(0f, 360f)
                quadTo(98f, 266f, 221f, 213f)
                quadTo(344f, 160f, 480f, 160f)
                quadTo(616f, 160f, 739f, 213f)
                quadTo(862f, 266f, 960f, 360f)
                lineTo(480f, 840f)
                close()
                moveTo(130f, 408f)
                quadTo(205f, 348f, 294f, 314f)
                quadTo(383f, 280f, 480f, 280f)
                quadTo(577f, 280f, 666f, 314f)
                quadTo(755f, 348f, 830f, 408f)
                lineTo(872f, 366f)
                quadTo(787f, 300f, 687.5f, 260f)
                quadTo(588f, 220f, 480f, 220f)
                quadTo(372f, 220f, 272.5f, 260f)
                quadTo(173f, 300f, 88f, 366f)
                lineTo(130f, 408f)
                close()
            }
        }.build()
        return _NetworkWifi!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkWifi: ImageVector? = null
