package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NestWakeOnPress: ImageVector
    get() {
        if (_NestWakeOnPress != null) {
            return _NestWakeOnPress!!
        }
        _NestWakeOnPress = ImageVector.Builder(
            name = "NestWakeOnPress",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 519f)
                lineTo(780f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 519f)
                lineTo(780f, 519f)
                close()
                moveTo(268f, 840f)
                lineTo(38f, 610f)
                lineTo(125f, 520f)
                lineTo(240f, 546f)
                lineTo(240f, 220f)
                quadTo(240f, 178f, 269f, 149f)
                quadTo(298f, 120f, 340f, 120f)
                quadTo(382f, 120f, 411f, 149f)
                quadTo(440f, 178f, 440f, 220f)
                lineTo(440f, 400f)
                lineTo(476f, 400f)
                lineTo(684f, 494f)
                lineTo(627f, 840f)
                lineTo(268f, 840f)
                close()
                moveTo(294f, 780f)
                lineTo(575f, 780f)
                lineTo(618f, 531f)
                lineTo(435f, 448f)
                lineTo(380f, 448f)
                lineTo(380f, 220f)
                quadTo(380f, 202f, 369f, 191f)
                quadTo(358f, 180f, 340f, 180f)
                quadTo(322f, 180f, 311f, 191f)
                quadTo(300f, 202f, 300f, 220f)
                lineTo(300f, 619f)
                lineTo(146f, 586f)
                lineTo(123f, 609f)
                lineTo(294f, 780f)
                close()
                moveTo(294f, 780f)
                lineTo(575f, 780f)
                lineTo(294f, 780f)
                close()
            }
        }.build()
        return _NestWakeOnPress!!
    }

@Suppress("ObjectPropertyName")
private var _NestWakeOnPress: ImageVector? = null
