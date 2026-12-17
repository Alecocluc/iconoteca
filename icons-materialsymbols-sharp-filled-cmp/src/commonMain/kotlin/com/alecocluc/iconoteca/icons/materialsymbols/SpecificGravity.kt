package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SpecificGravity: ImageVector
    get() {
        if (_SpecificGravity != null) {
            return _SpecificGravity!!
        }
        _SpecificGravity = ImageVector.Builder(
            name = "SpecificGravity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 880f)
                lineTo(120f, 80f)
                lineTo(840f, 80f)
                lineTo(752f, 880f)
                lineTo(208f, 880f)
                close()
                moveTo(207.84f, 330f)
                lineTo(378f, 330f)
                quadTo(398.44f, 311f, 424.72f, 300.5f)
                quadTo(451f, 290f, 480f, 290f)
                quadTo(509f, 290f, 535.28f, 300.5f)
                quadTo(561.56f, 311f, 582f, 330f)
                lineTo(752f, 330f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(207.84f, 330f)
                close()
                moveTo(480f, 530f)
                quadTo(518f, 530f, 544f, 503.56f)
                quadTo(570f, 477.12f, 570f, 440f)
                quadTo(570f, 402f, 544f, 376f)
                quadTo(518f, 350f, 480.5f, 350f)
                quadTo(443f, 350f, 416.5f, 376f)
                quadTo(390f, 402f, 390f, 439.5f)
                quadTo(390f, 477f, 416.44f, 503.5f)
                quadTo(442.88f, 530f, 480f, 530f)
                close()
            }
        }.build()
        return _SpecificGravity!!
    }

@Suppress("ObjectPropertyName")
private var _SpecificGravity: ImageVector? = null
