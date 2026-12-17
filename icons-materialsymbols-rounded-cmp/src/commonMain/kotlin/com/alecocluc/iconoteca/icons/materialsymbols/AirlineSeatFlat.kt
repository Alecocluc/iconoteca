package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AirlineSeatFlat: ImageVector
    get() {
        if (_AirlineSeatFlat != null) {
            return _AirlineSeatFlat!!
        }
        _AirlineSeatFlat = ImageVector.Builder(
            name = "AirlineSeatFlat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 560f)
                quadTo(377.25f, 560f, 368.63f, 551.37f)
                quadTo(360f, 542.75f, 360f, 530f)
                lineTo(360f, 340f)
                quadTo(360f, 315.25f, 377.63f, 297.62f)
                quadTo(395.25f, 280f, 420f, 280f)
                lineTo(728f, 280f)
                quadTo(791f, 280f, 835f, 324f)
                quadTo(879f, 368f, 879f, 431f)
                lineTo(879f, 530f)
                quadTo(879f, 542.75f, 870.38f, 551.37f)
                quadTo(861.75f, 560f, 849f, 560f)
                lineTo(390f, 560f)
                close()
                moveTo(420f, 340f)
                lineTo(420f, 500f)
                lineTo(420f, 340f)
                close()
                moveTo(850f, 680f)
                lineTo(110f, 680f)
                quadTo(97.25f, 680f, 88.63f, 671.32f)
                quadTo(80f, 662.65f, 80f, 649.82f)
                quadTo(80f, 637f, 88.63f, 628.5f)
                quadTo(97.25f, 620f, 110f, 620f)
                lineTo(850f, 620f)
                quadTo(862.75f, 620f, 871.38f, 628.68f)
                quadTo(880f, 637.35f, 880f, 650.18f)
                quadTo(880f, 663f, 871.38f, 671.5f)
                quadTo(862.75f, 680f, 850f, 680f)
                close()
                moveTo(115f, 525f)
                quadTo(80f, 490f, 80f, 440f)
                quadTo(80f, 390f, 115f, 355f)
                quadTo(150f, 320f, 200f, 320f)
                quadTo(250f, 320f, 285f, 355f)
                quadTo(320f, 390f, 320f, 440f)
                quadTo(320f, 490f, 285f, 525f)
                quadTo(250f, 560f, 200f, 560f)
                quadTo(150f, 560f, 115f, 525f)
                close()
                moveTo(242.5f, 482.5f)
                quadTo(260f, 465f, 260f, 440f)
                quadTo(260f, 415f, 242.5f, 397.5f)
                quadTo(225f, 380f, 200f, 380f)
                quadTo(175f, 380f, 157.5f, 397.5f)
                quadTo(140f, 415f, 140f, 440f)
                quadTo(140f, 465f, 157.5f, 482.5f)
                quadTo(175f, 500f, 200f, 500f)
                quadTo(225f, 500f, 242.5f, 482.5f)
                close()
                moveTo(420f, 500f)
                lineTo(819f, 500f)
                lineTo(819f, 431f)
                quadTo(819f, 393.46f, 792.27f, 366.73f)
                quadTo(765.54f, 340f, 728f, 340f)
                lineTo(420f, 340f)
                lineTo(420f, 500f)
                close()
                moveTo(200f, 440f)
                close()
            }
        }.build()
        return _AirlineSeatFlat!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlat: ImageVector? = null
