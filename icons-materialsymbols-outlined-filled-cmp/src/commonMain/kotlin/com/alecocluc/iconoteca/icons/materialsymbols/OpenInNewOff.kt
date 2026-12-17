package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OpenInNewOff: ImageVector
    get() {
        if (_OpenInNewOff != null) {
            return _OpenInNewOff!!
        }
        _OpenInNewOff = ImageVector.Builder(
            name = "OpenInNewOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(754f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 206f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(180f, 780f)
                lineTo(694f, 780f)
                lineTo(459f, 544f)
                lineTo(382f, 621f)
                lineTo(340f, 578f)
                lineTo(416f, 502f)
                lineTo(180f, 266f)
                lineTo(180f, 780f)
                close()
                moveTo(266f, 180f)
                lineTo(206f, 120f)
                lineTo(459f, 120f)
                lineTo(459f, 180f)
                lineTo(266f, 180f)
                close()
                moveTo(545f, 458f)
                lineTo(502f, 416f)
                lineTo(738f, 180f)
                lineTo(519f, 180f)
                lineTo(519f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 441f)
                lineTo(780f, 441f)
                lineTo(780f, 223f)
                lineTo(545f, 458f)
                close()
                moveTo(840f, 754f)
                lineTo(780f, 694f)
                lineTo(780f, 501f)
                lineTo(840f, 501f)
                lineTo(840f, 754f)
                close()
            }
        }.build()
        return _OpenInNewOff!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNewOff: ImageVector? = null
