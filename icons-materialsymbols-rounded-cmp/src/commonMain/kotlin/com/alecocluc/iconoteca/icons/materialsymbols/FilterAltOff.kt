package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FilterAltOff: ImageVector
    get() {
        if (_FilterAltOff != null) {
            return _FilterAltOff!!
        }
        _FilterAltOff = ImageVector.Builder(
            name = "FilterAltOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 495f)
                lineTo(537f, 452f)
                lineTo(720f, 220f)
                lineTo(305f, 220f)
                lineTo(245f, 160f)
                lineTo(772f, 160f)
                quadTo(793f, 160f, 803f, 179f)
                quadTo(813f, 198f, 799f, 215f)
                lineTo(580f, 495f)
                close()
                moveTo(560f, 646f)
                lineTo(560f, 760f)
                quadTo(560f, 777f, 548.5f, 788.5f)
                quadTo(537f, 800f, 520f, 800f)
                lineTo(440f, 800f)
                quadTo(423f, 800f, 411.5f, 788.5f)
                quadTo(400f, 777f, 400f, 760f)
                lineTo(400f, 486f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 146.5f)
                quadTo(73f, 134f, 82f, 125f)
                quadTo(91f, 116f, 103.5f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 835f, 877f)
                quadTo(826f, 886f, 813.5f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                lineTo(560f, 646f)
                close()
                moveTo(537f, 452f)
                close()
            }
        }.build()
        return _FilterAltOff!!
    }

@Suppress("ObjectPropertyName")
private var _FilterAltOff: ImageVector? = null
