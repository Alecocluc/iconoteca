package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Hov: ImageVector
    get() {
        if (_Hov != null) {
            return _Hov!!
        }
        _Hov = ImageVector.Builder(
            name = "Hov",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(465.5f, 848.5f)
                quadTo(459f, 845f, 454f, 837f)
                lineTo(259f, 511f)
                quadTo(254f, 503f, 252f, 495.5f)
                quadTo(250f, 488f, 250f, 480f)
                quadTo(250f, 472f, 252f, 464.5f)
                quadTo(254f, 457f, 259f, 449f)
                lineTo(454f, 123f)
                quadTo(459f, 115f, 465.5f, 111.5f)
                quadTo(472f, 108f, 480f, 108f)
                quadTo(488f, 108f, 494.5f, 111.5f)
                quadTo(501f, 115f, 506f, 123f)
                lineTo(701f, 449f)
                quadTo(706f, 457f, 708f, 464.5f)
                quadTo(710f, 472f, 710f, 480f)
                quadTo(710f, 488f, 708f, 495.5f)
                quadTo(706f, 503f, 701f, 511f)
                lineTo(506f, 837f)
                quadTo(501f, 845f, 494.5f, 848.5f)
                quadTo(488f, 852f, 480f, 852f)
                quadTo(472f, 852f, 465.5f, 848.5f)
                close()
                moveTo(480f, 763f)
                lineTo(650f, 480f)
                lineTo(480f, 197f)
                lineTo(310f, 480f)
                lineTo(480f, 763f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Hov!!
    }

@Suppress("ObjectPropertyName")
private var _Hov: ImageVector? = null
