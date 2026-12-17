package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PaymentArrowDown: ImageVector
    get() {
        if (_PaymentArrowDown != null) {
            return _PaymentArrowDown!!
        }
        _PaymentArrowDown = ImageVector.Builder(
            name = "PaymentArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(479.76f, 430f)
                quadTo(438f, 430f, 409f, 400.76f)
                quadTo(380f, 371.53f, 380f, 329.76f)
                quadTo(380f, 288f, 409.24f, 259f)
                quadTo(438.47f, 230f, 480.24f, 230f)
                quadTo(522f, 230f, 551f, 259.24f)
                quadTo(580f, 288.47f, 580f, 330.24f)
                quadTo(580f, 372f, 550.76f, 401f)
                quadTo(521.53f, 430f, 479.76f, 430f)
                close()
                moveTo(180f, 580f)
                quadTo(155.25f, 580f, 137.63f, 562.37f)
                quadTo(120f, 544.75f, 120f, 520f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(804.75f, 80f, 822.38f, 97.62f)
                quadTo(840f, 115.25f, 840f, 140f)
                lineTo(840f, 520f)
                quadTo(840f, 544.75f, 822.38f, 562.37f)
                quadTo(804.75f, 580f, 780f, 580f)
                lineTo(180f, 580f)
                close()
                moveTo(280f, 520f)
                lineTo(680f, 520f)
                quadTo(680f, 478f, 709f, 449f)
                quadTo(738f, 420f, 780f, 420f)
                lineTo(780f, 240f)
                quadTo(738f, 240f, 709f, 211f)
                quadTo(680f, 182f, 680f, 140f)
                lineTo(280f, 140f)
                quadTo(280f, 182f, 251f, 211f)
                quadTo(222f, 240f, 180f, 240f)
                lineTo(180f, 420f)
                quadTo(222f, 420f, 251f, 449f)
                quadTo(280f, 478f, 280f, 520f)
                close()
                moveTo(180f, 520f)
                lineTo(180f, 140f)
                lineTo(180f, 520f)
                close()
                moveTo(480f, 880f)
                lineTo(606f, 754f)
                lineTo(564f, 712f)
                lineTo(510f, 766f)
                lineTo(510f, 640f)
                lineTo(450f, 640f)
                lineTo(450f, 766f)
                lineTo(396f, 712f)
                lineTo(354f, 754f)
                lineTo(480f, 880f)
                close()
            }
        }.build()
        return _PaymentArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentArrowDown: ImageVector? = null
