package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AssignmentTurnedIn: ImageVector
    get() {
        if (_AssignmentTurnedIn != null) {
            return _AssignmentTurnedIn!!
        }
        _AssignmentTurnedIn = ImageVector.Builder(
            name = "AssignmentTurnedIn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(423f, 545f)
                lineTo(323f, 445f)
                quadTo(314f, 436f, 302f, 436f)
                quadTo(290f, 436f, 281f, 445f)
                quadTo(272f, 454f, 272.5f, 466f)
                quadTo(273f, 478f, 281f, 487f)
                lineTo(402f, 610f)
                quadTo(411f, 619f, 423f, 619f)
                quadTo(435f, 619f, 444f, 610f)
                lineTo(679f, 375f)
                quadTo(688f, 366f, 688f, 353.5f)
                quadTo(688f, 341f, 679f, 332f)
                quadTo(670f, 323f, 657.5f, 323f)
                quadTo(645f, 323f, 636f, 332f)
                lineTo(423f, 545f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(385f, 120f)
                quadTo(390f, 85f, 417f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543f, 62.5f)
                quadTo(570f, 85f, 575f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(504.5f, 152.5f)
                quadTo(515f, 142f, 515f, 128f)
                quadTo(515f, 114f, 504.5f, 103.5f)
                quadTo(494f, 93f, 480f, 93f)
                quadTo(466f, 93f, 455.5f, 103.5f)
                quadTo(445f, 114f, 445f, 128f)
                quadTo(445f, 142f, 455.5f, 152.5f)
                quadTo(466f, 163f, 480f, 163f)
                quadTo(494f, 163f, 504.5f, 152.5f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _AssignmentTurnedIn!!
    }

@Suppress("ObjectPropertyName")
private var _AssignmentTurnedIn: ImageVector? = null
