package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Close: ImageVector
    get() {
        if (_Close != null) {
            return _Close!!
        }
        _Close = ImageVector.Builder(
            name = "Close",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 522f)
                lineTo(270f, 732f)
                quadTo(261f, 741f, 249f, 741f)
                quadTo(237f, 741f, 228f, 732f)
                quadTo(219f, 723f, 219f, 711f)
                quadTo(219f, 699f, 228f, 690f)
                lineTo(438f, 480f)
                lineTo(228f, 270f)
                quadTo(219f, 261f, 219f, 249f)
                quadTo(219f, 237f, 228f, 228f)
                quadTo(237f, 219f, 249f, 219f)
                quadTo(261f, 219f, 270f, 228f)
                lineTo(480f, 438f)
                lineTo(690f, 228f)
                quadTo(699f, 219f, 711f, 219f)
                quadTo(723f, 219f, 732f, 228f)
                quadTo(741f, 237f, 741f, 249f)
                quadTo(741f, 261f, 732f, 270f)
                lineTo(522f, 480f)
                lineTo(732f, 690f)
                quadTo(741f, 699f, 741f, 711f)
                quadTo(741f, 723f, 732f, 732f)
                quadTo(723f, 741f, 711f, 741f)
                quadTo(699f, 741f, 690f, 732f)
                lineTo(480f, 522f)
                close()
            }
        }.build()
        return _Close!!
    }

@Suppress("ObjectPropertyName")
private var _Close: ImageVector? = null
