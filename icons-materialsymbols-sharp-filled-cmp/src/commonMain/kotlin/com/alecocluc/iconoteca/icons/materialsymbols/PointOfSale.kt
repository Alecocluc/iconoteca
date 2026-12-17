package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PointOfSale: ImageVector
    get() {
        if (_PointOfSale != null) {
            return _PointOfSale!!
        }
        _PointOfSale = ImageVector.Builder(
            name = "PointOfSale",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 330f)
                lineTo(200f, 80f)
                lineTo(760f, 80f)
                lineTo(760f, 330f)
                lineTo(200f, 330f)
                close()
                moveTo(260f, 270f)
                lineTo(700f, 270f)
                lineTo(700f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 270f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 750f)
                lineTo(880f, 750f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(80f, 720f)
                lineTo(241f, 360f)
                lineTo(719f, 360f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(320f, 640f)
                lineTo(400f, 640f)
                lineTo(400f, 600f)
                lineTo(320f, 600f)
                lineTo(320f, 640f)
                close()
                moveTo(320f, 560f)
                lineTo(400f, 560f)
                lineTo(400f, 520f)
                lineTo(320f, 520f)
                lineTo(320f, 560f)
                close()
                moveTo(320f, 480f)
                lineTo(400f, 480f)
                lineTo(400f, 440f)
                lineTo(320f, 440f)
                lineTo(320f, 480f)
                close()
                moveTo(440f, 640f)
                lineTo(520f, 640f)
                lineTo(520f, 600f)
                lineTo(440f, 600f)
                lineTo(440f, 640f)
                close()
                moveTo(440f, 560f)
                lineTo(520f, 560f)
                lineTo(520f, 520f)
                lineTo(440f, 520f)
                lineTo(440f, 560f)
                close()
                moveTo(440f, 480f)
                lineTo(520f, 480f)
                lineTo(520f, 440f)
                lineTo(440f, 440f)
                lineTo(440f, 480f)
                close()
                moveTo(560f, 640f)
                lineTo(640f, 640f)
                lineTo(640f, 600f)
                lineTo(560f, 600f)
                lineTo(560f, 640f)
                close()
                moveTo(560f, 560f)
                lineTo(640f, 560f)
                lineTo(640f, 520f)
                lineTo(560f, 520f)
                lineTo(560f, 560f)
                close()
                moveTo(560f, 480f)
                lineTo(640f, 480f)
                lineTo(640f, 440f)
                lineTo(560f, 440f)
                lineTo(560f, 480f)
                close()
            }
        }.build()
        return _PointOfSale!!
    }

@Suppress("ObjectPropertyName")
private var _PointOfSale: ImageVector? = null
