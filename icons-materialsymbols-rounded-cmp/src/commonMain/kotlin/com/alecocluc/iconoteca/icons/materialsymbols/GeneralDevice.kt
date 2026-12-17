package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GeneralDevice: ImageVector
    get() {
        if (_GeneralDevice != null) {
            return _GeneralDevice!!
        }
        _GeneralDevice = ImageVector.Builder(
            name = "GeneralDevice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 750f)
                quadTo(337.25f, 750f, 328.63f, 741.37f)
                quadTo(320f, 732.75f, 320f, 720f)
                lineTo(320f, 180f)
                quadTo(320f, 155.25f, 337.63f, 137.62f)
                quadTo(355.25f, 120f, 380f, 120f)
                lineTo(580f, 120f)
                quadTo(604.75f, 120f, 622.38f, 137.62f)
                quadTo(640f, 155.25f, 640f, 180f)
                lineTo(640f, 720f)
                quadTo(640f, 732.75f, 631.38f, 741.37f)
                quadTo(622.75f, 750f, 610f, 750f)
                lineTo(350f, 750f)
                close()
                moveTo(380f, 690f)
                lineTo(580f, 690f)
                lineTo(580f, 180f)
                lineTo(380f, 180f)
                lineTo(380f, 690f)
                close()
                moveTo(350f, 780f)
                lineTo(610f, 780f)
                quadTo(622.75f, 780f, 631.38f, 788.68f)
                quadTo(640f, 797.35f, 640f, 810.18f)
                quadTo(640f, 823f, 631.38f, 831.5f)
                quadTo(622.75f, 840f, 610f, 840f)
                lineTo(350f, 840f)
                quadTo(337.25f, 840f, 328.63f, 831.32f)
                quadTo(320f, 822.65f, 320f, 809.82f)
                quadTo(320f, 797f, 328.63f, 788.5f)
                quadTo(337.25f, 780f, 350f, 780f)
                close()
                moveTo(380f, 690f)
                lineTo(580f, 690f)
                lineTo(380f, 690f)
                close()
            }
        }.build()
        return _GeneralDevice!!
    }

@Suppress("ObjectPropertyName")
private var _GeneralDevice: ImageVector? = null
