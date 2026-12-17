package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Rsvp: ImageVector
    get() {
        if (_Rsvp != null) {
            return _Rsvp!!
        }
        _Rsvp = ImageVector.Builder(
            name = "Rsvp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 600f)
                lineTo(40f, 360f)
                lineTo(234f, 360f)
                lineTo(234f, 513f)
                lineTo(196f, 513f)
                lineTo(231f, 600f)
                lineTo(179f, 600f)
                lineTo(145f, 514f)
                lineTo(88f, 514f)
                lineTo(88f, 600f)
                lineTo(40f, 600f)
                close()
                moveTo(286f, 600f)
                lineTo(286f, 552f)
                lineTo(406f, 552f)
                lineTo(406f, 504f)
                lineTo(286f, 504f)
                lineTo(286f, 360f)
                lineTo(454f, 360f)
                lineTo(454f, 408f)
                lineTo(334f, 408f)
                lineTo(334f, 456f)
                lineTo(454f, 456f)
                lineTo(454f, 600f)
                lineTo(286f, 600f)
                close()
                moveTo(563.5f, 600f)
                lineTo(497f, 360f)
                lineTo(548f, 360f)
                lineTo(592f, 524f)
                lineTo(636f, 360f)
                lineTo(687f, 360f)
                lineTo(620.5f, 600f)
                lineTo(563.5f, 600f)
                close()
                moveTo(726f, 600f)
                lineTo(726f, 360f)
                lineTo(920f, 360f)
                lineTo(920f, 514f)
                lineTo(774f, 514f)
                lineTo(774f, 600f)
                lineTo(726f, 600f)
                close()
                moveTo(88f, 466f)
                lineTo(186f, 466f)
                lineTo(186f, 408f)
                lineTo(88f, 408f)
                lineTo(88f, 466f)
                close()
                moveTo(774f, 466f)
                lineTo(872f, 466f)
                lineTo(872f, 408f)
                lineTo(774f, 408f)
                lineTo(774f, 466f)
                close()
            }
        }.build()
        return _Rsvp!!
    }

@Suppress("ObjectPropertyName")
private var _Rsvp: ImageVector? = null
