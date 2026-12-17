package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InkEraserOff: ImageVector
    get() {
        if (_InkEraserOff != null) {
            return _InkEraserOff!!
        }
        _InkEraserOff = ImageVector.Builder(
            name = "InkEraserOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(605f, 691f)
                lineTo(503f, 800f)
                lineTo(179f, 800f)
                lineTo(98f, 716f)
                quadTo(80f, 699f, 80.5f, 674.5f)
                quadTo(81f, 650f, 97f, 633f)
                lineTo(313f, 399f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(206f, 740f)
                lineTo(480f, 740f)
                lineTo(563f, 649f)
                lineTo(354f, 440f)
                lineTo(142f, 674f)
                lineTo(206f, 740f)
                close()
                moveTo(688f, 602f)
                lineTo(646f, 560f)
                lineTo(804f, 388f)
                lineTo(597f, 171f)
                lineTo(436f, 350f)
                lineTo(395f, 309f)
                lineTo(555f, 135f)
                quadTo(571f, 118f, 595.57f, 118f)
                quadTo(620.13f, 118f, 637f, 135f)
                lineTo(842f, 350f)
                quadTo(859f, 367f, 860f, 392f)
                quadTo(861f, 417f, 844f, 434f)
                lineTo(688f, 602f)
                close()
                moveTo(541f, 455f)
                close()
                moveTo(459f, 544f)
                close()
            }
        }.build()
        return _InkEraserOff!!
    }

@Suppress("ObjectPropertyName")
private var _InkEraserOff: ImageVector? = null
