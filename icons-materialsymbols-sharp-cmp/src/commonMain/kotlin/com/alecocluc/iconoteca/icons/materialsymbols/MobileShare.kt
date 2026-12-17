package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileShare: ImageVector
    get() {
        if (_MobileShare != null) {
            return _MobileShare!!
        }
        _MobileShare = ImageVector.Builder(
            name = "MobileShare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 630f)
                lineTo(380f, 630f)
                lineTo(380f, 510f)
                lineTo(523f, 510f)
                lineTo(469f, 563f)
                lineTo(512f, 606f)
                lineTo(638f, 480f)
                lineTo(512f, 354f)
                lineTo(470f, 396f)
                lineTo(523f, 450f)
                lineTo(320f, 450f)
                lineTo(320f, 630f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileShare!!
    }

@Suppress("ObjectPropertyName")
private var _MobileShare: ImageVector? = null
