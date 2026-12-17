package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MoveItem: ImageVector
    get() {
        if (_MoveItem != null) {
            return _MoveItem!!
        }
        _MoveItem = ImageVector.Builder(
            name = "MoveItem",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(824f, 510f)
                lineTo(353f, 510f)
                quadTo(340.25f, 510f, 331.63f, 501.32f)
                quadTo(323f, 492.65f, 323f, 479.82f)
                quadTo(323f, 467f, 331.63f, 458.5f)
                quadTo(340.25f, 450f, 353f, 450f)
                lineTo(824f, 450f)
                lineTo(756f, 382f)
                quadTo(747f, 373f, 747f, 361f)
                quadTo(747f, 349f, 755.61f, 340f)
                quadTo(765f, 331f, 777.5f, 331f)
                quadTo(790f, 331f, 799f, 340f)
                lineTo(919f, 459f)
                quadTo(928f, 468f, 928f, 480f)
                quadTo(928f, 492f, 919f, 501f)
                lineTo(799f, 621f)
                quadTo(790.2f, 630f, 778.1f, 629.5f)
                quadTo(766f, 629f, 756.61f, 620f)
                quadTo(748f, 611f, 748f, 598.5f)
                quadTo(748f, 586f, 757f, 577f)
                lineTo(824f, 510f)
                close()
                moveTo(580f, 360f)
                lineTo(580f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(580f, 780f)
                lineTo(580f, 600f)
                quadTo(580f, 587.25f, 588.68f, 578.62f)
                quadTo(597.35f, 570f, 610.18f, 570f)
                quadTo(623f, 570f, 631.5f, 578.62f)
                quadTo(640f, 587.25f, 640f, 600f)
                lineTo(640f, 780f)
                quadTo(640f, 804.75f, 622.38f, 822.37f)
                quadTo(604.75f, 840f, 580f, 840f)
                lineTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(580f, 120f)
                quadTo(604.75f, 120f, 622.38f, 137.62f)
                quadTo(640f, 155.25f, 640f, 180f)
                lineTo(640f, 360f)
                quadTo(640f, 372.75f, 631.32f, 381.37f)
                quadTo(622.65f, 390f, 609.82f, 390f)
                quadTo(597f, 390f, 588.5f, 381.37f)
                quadTo(580f, 372.75f, 580f, 360f)
                close()
            }
        }.build()
        return _MoveItem!!
    }

@Suppress("ObjectPropertyName")
private var _MoveItem: ImageVector? = null
