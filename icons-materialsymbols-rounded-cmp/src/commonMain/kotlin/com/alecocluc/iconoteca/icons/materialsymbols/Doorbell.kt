package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Doorbell: ImageVector
    get() {
        if (_Doorbell != null) {
            return _Doorbell!!
        }
        _Doorbell = ImageVector.Builder(
            name = "Doorbell",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(503f, 681.5f)
                quadTo(513f, 673f, 515f, 660f)
                lineTo(445f, 660f)
                quadTo(447f, 673f, 457f, 681.5f)
                quadTo(467f, 690f, 480f, 690f)
                quadTo(493f, 690f, 503f, 681.5f)
                close()
                moveTo(340f, 640f)
                lineTo(620f, 640f)
                quadTo(626f, 640f, 630.5f, 635.5f)
                quadTo(635f, 631f, 635f, 625f)
                quadTo(635f, 619f, 630.5f, 614.5f)
                quadTo(626f, 610f, 620f, 610f)
                lineTo(595f, 610f)
                lineTo(595f, 511f)
                quadTo(595f, 468.4f, 571f, 433.54f)
                quadTo(547f, 398.68f, 505f, 389f)
                lineTo(505f, 375f)
                quadTo(505f, 364.17f, 497.88f, 357.08f)
                quadTo(490.77f, 350f, 479.88f, 350f)
                quadTo(469f, 350f, 462f, 357.08f)
                quadTo(455f, 364.17f, 455f, 375f)
                lineTo(455f, 389f)
                quadTo(413f, 398.68f, 389f, 433.54f)
                quadTo(365f, 468.4f, 365f, 511f)
                lineTo(365f, 610f)
                lineTo(340f, 610f)
                quadTo(334f, 610f, 329.5f, 614.5f)
                quadTo(325f, 619f, 325f, 625f)
                quadTo(325f, 631f, 329.5f, 635.5f)
                quadTo(334f, 640f, 340f, 640f)
                close()
                moveTo(160f, 780f)
                lineTo(160f, 390f)
                quadTo(160f, 375.75f, 166.38f, 363f)
                quadTo(172.75f, 350.25f, 184f, 342f)
                lineTo(444f, 147f)
                quadTo(452.3f, 141f, 461.34f, 138f)
                quadTo(470.39f, 135f, 480.2f, 135f)
                quadTo(490f, 135f, 498.91f, 138f)
                quadTo(507.83f, 141f, 516f, 147f)
                lineTo(776f, 342f)
                quadTo(787.25f, 350.25f, 793.63f, 363f)
                quadTo(800f, 375.75f, 800f, 390f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _Doorbell!!
    }

@Suppress("ObjectPropertyName")
private var _Doorbell: ImageVector? = null
