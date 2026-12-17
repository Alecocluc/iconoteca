package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Infrared: ImageVector
    get() {
        if (_Infrared != null) {
            return _Infrared!!
        }
        _Infrared = ImageVector.Builder(
            name = "Infrared",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(544f, 784f)
                lineTo(502f, 742f)
                quadTo(553f, 691f, 581.5f, 624f)
                quadTo(610f, 557f, 610f, 480f)
                quadTo(610f, 403f, 581.5f, 336f)
                quadTo(553f, 269f, 502f, 218f)
                lineTo(544f, 176f)
                quadTo(603f, 235f, 636.5f, 312.5f)
                quadTo(670f, 390f, 670f, 480f)
                quadTo(670f, 570f, 636.5f, 647.5f)
                quadTo(603f, 725f, 544f, 784f)
                close()
                moveTo(459f, 699f)
                lineTo(417f, 657f)
                quadTo(451f, 623f, 470.5f, 577.5f)
                quadTo(490f, 532f, 490f, 480f)
                quadTo(490f, 428f, 470.5f, 382.5f)
                quadTo(451f, 337f, 417f, 303f)
                lineTo(459f, 261f)
                quadTo(501f, 303f, 525.5f, 359f)
                quadTo(550f, 415f, 550f, 480f)
                quadTo(550f, 545f, 525.5f, 601f)
                quadTo(501f, 657f, 459f, 699f)
                close()
                moveTo(374f, 614f)
                lineTo(332f, 572f)
                quadTo(350f, 554f, 360f, 530.5f)
                quadTo(370f, 507f, 370f, 480f)
                quadTo(370f, 453f, 360f, 429.5f)
                quadTo(350f, 406f, 332f, 388f)
                lineTo(374f, 346f)
                quadTo(400f, 372f, 415f, 406.5f)
                quadTo(430f, 441f, 430f, 480f)
                quadTo(430f, 519f, 415f, 553.5f)
                quadTo(400f, 588f, 374f, 614f)
                close()
                moveTo(180f, 800f)
                lineTo(180f, 160f)
                lineTo(240f, 160f)
                lineTo(240f, 410f)
                quadTo(269f, 410f, 289.5f, 430.5f)
                quadTo(310f, 451f, 310f, 480f)
                quadTo(310f, 509f, 289.5f, 529.5f)
                quadTo(269f, 550f, 240f, 550f)
                lineTo(240f, 800f)
                lineTo(180f, 800f)
                close()
            }
        }.build()
        return _Infrared!!
    }

@Suppress("ObjectPropertyName")
private var _Infrared: ImageVector? = null
