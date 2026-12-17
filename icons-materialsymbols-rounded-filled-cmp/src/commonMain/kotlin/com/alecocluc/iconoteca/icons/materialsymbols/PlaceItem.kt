package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PlaceItem: ImageVector
    get() {
        if (_PlaceItem != null) {
            return _PlaceItem!!
        }
        _PlaceItem = ImageVector.Builder(
            name = "PlaceItem",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 340f)
                quadTo(120f, 315.25f, 137.63f, 297.62f)
                quadTo(155.25f, 280f, 180f, 280f)
                lineTo(360f, 280f)
                quadTo(372.75f, 280f, 381.38f, 288.68f)
                quadTo(390f, 297.35f, 390f, 310.18f)
                quadTo(390f, 323f, 381.38f, 331.5f)
                quadTo(372.75f, 340f, 360f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 340f)
                lineTo(600f, 340f)
                quadTo(587.25f, 340f, 578.63f, 331.32f)
                quadTo(570f, 322.65f, 570f, 309.82f)
                quadTo(570f, 297f, 578.63f, 288.5f)
                quadTo(587.25f, 280f, 600f, 280f)
                lineTo(780f, 280f)
                quadTo(804.75f, 280f, 822.38f, 297.62f)
                quadTo(840f, 315.25f, 840f, 340f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(510f, 521f)
                lineTo(578f, 453f)
                quadTo(586.5f, 444f, 599.25f, 444f)
                quadTo(612f, 444f, 621f, 453f)
                quadTo(630f, 462f, 630f, 474.5f)
                quadTo(630f, 487f, 621f, 496f)
                lineTo(501f, 616f)
                quadTo(492f, 625f, 480f, 625f)
                quadTo(468f, 625f, 459f, 616f)
                lineTo(339f, 496f)
                quadTo(330f, 487f, 330.5f, 474.5f)
                quadTo(331f, 462f, 340f, 453f)
                quadTo(349f, 444f, 361.5f, 444f)
                quadTo(374f, 444f, 383f, 453f)
                lineTo(450f, 521f)
                lineTo(450f, 30f)
                quadTo(450f, 17.25f, 458.68f, 8.62f)
                quadTo(467.35f, 0f, 480.18f, 0f)
                quadTo(493f, 0f, 501.5f, 8.62f)
                quadTo(510f, 17.25f, 510f, 30f)
                lineTo(510f, 521f)
                close()
            }
        }.build()
        return _PlaceItem!!
    }

@Suppress("ObjectPropertyName")
private var _PlaceItem: ImageVector? = null
