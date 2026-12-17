package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Restaurant: ImageVector
    get() {
        if (_Restaurant != null) {
            return _Restaurant!!
        }
        _Restaurant = ImageVector.Builder(
            name = "Restaurant",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 880f)
                lineTo(285f, 512f)
                quadTo(233f, 501f, 196.5f, 459.5f)
                quadTo(160f, 418f, 160f, 360f)
                lineTo(160f, 80f)
                lineTo(220f, 80f)
                lineTo(220f, 360f)
                lineTo(285f, 360f)
                lineTo(285f, 80f)
                lineTo(345f, 80f)
                lineTo(345f, 360f)
                lineTo(410f, 360f)
                lineTo(410f, 80f)
                lineTo(470f, 80f)
                lineTo(470f, 360f)
                quadTo(470f, 418f, 433.5f, 459.5f)
                quadTo(397f, 501f, 345f, 512f)
                lineTo(345f, 880f)
                lineTo(285f, 880f)
                close()
                moveTo(700f, 880f)
                lineTo(700f, 560f)
                lineTo(585f, 560f)
                lineTo(585f, 255f)
                quadTo(585f, 176f, 633f, 128f)
                quadTo(681f, 80f, 760f, 80f)
                lineTo(760f, 880f)
                lineTo(700f, 880f)
                close()
            }
        }.build()
        return _Restaurant!!
    }

@Suppress("ObjectPropertyName")
private var _Restaurant: ImageVector? = null
