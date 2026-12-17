package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MoveLocation: ImageVector
    get() {
        if (_MoveLocation != null) {
            return _MoveLocation!!
        }
        _MoveLocation = ImageVector.Builder(
            name = "MoveLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 880f)
                quadTo(239f, 743f, 159.5f, 625.5f)
                quadTo(80f, 508f, 80f, 408f)
                quadTo(80f, 258f, 176.5f, 169f)
                quadTo(273f, 80f, 400f, 80f)
                quadTo(527f, 80f, 623.5f, 169f)
                quadTo(720f, 258f, 720f, 408f)
                quadTo(720f, 424f, 718.5f, 440.5f)
                quadTo(717f, 457f, 712f, 474f)
                quadTo(658f, 480f, 616.5f, 507f)
                quadTo(575f, 534f, 549f, 575f)
                quadTo(523f, 616f, 515.5f, 664.5f)
                quadTo(508f, 713f, 525f, 763f)
                quadTo(497f, 792f, 466f, 821f)
                quadTo(435f, 850f, 400f, 880f)
                close()
                moveTo(492.5f, 566f)
                quadTo(534f, 542f, 559f, 502f)
                quadTo(525f, 476f, 485f, 463f)
                quadTo(445f, 450f, 400f, 450f)
                quadTo(355f, 450f, 315f, 463f)
                quadTo(275f, 476f, 241f, 502f)
                quadTo(266f, 542f, 307.5f, 566f)
                quadTo(349f, 590f, 400f, 590f)
                quadTo(451f, 590f, 492.5f, 566f)
                close()
                moveTo(400f, 390f)
                quadTo(429f, 390f, 449.5f, 369.5f)
                quadTo(470f, 349f, 470f, 320f)
                quadTo(470f, 291f, 449.5f, 270.5f)
                quadTo(429f, 250f, 400f, 250f)
                quadTo(371f, 250f, 350.5f, 270.5f)
                quadTo(330f, 291f, 330f, 320f)
                quadTo(330f, 349f, 350.5f, 369.5f)
                quadTo(371f, 390f, 400f, 390f)
                close()
                moveTo(751f, 840f)
                lineTo(709f, 798f)
                lineTo(782f, 724f)
                lineTo(577f, 724f)
                lineTo(577f, 664f)
                lineTo(782f, 664f)
                lineTo(709f, 590f)
                lineTo(751f, 548f)
                lineTo(897f, 694f)
                lineTo(751f, 840f)
                close()
            }
        }.build()
        return _MoveLocation!!
    }

@Suppress("ObjectPropertyName")
private var _MoveLocation: ImageVector? = null
