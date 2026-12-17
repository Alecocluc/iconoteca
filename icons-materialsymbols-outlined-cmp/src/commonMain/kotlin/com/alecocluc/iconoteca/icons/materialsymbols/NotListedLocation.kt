package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NotListedLocation: ImageVector
    get() {
        if (_NotListedLocation != null) {
            return _NotListedLocation!!
        }
        _NotListedLocation = ImageVector.Builder(
            name = "NotListedLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(506f, 624f)
                quadTo(517f, 613f, 517f, 598f)
                quadTo(517f, 583f, 506f, 572f)
                quadTo(495f, 561f, 480f, 561f)
                quadTo(465f, 561f, 454f, 572f)
                quadTo(443f, 583f, 443f, 598f)
                quadTo(443f, 613f, 454f, 624f)
                quadTo(465f, 635f, 480f, 635f)
                quadTo(495f, 635f, 506f, 624f)
                close()
                moveTo(455f, 511f)
                lineTo(505f, 511f)
                quadTo(505f, 496f, 505.5f, 485f)
                quadTo(506f, 474f, 511f, 466f)
                quadTo(515f, 458f, 522f, 451f)
                quadTo(529f, 444f, 547f, 427f)
                quadTo(570f, 407f, 579.5f, 387.5f)
                quadTo(589f, 368f, 589f, 342f)
                quadTo(589f, 297f, 560.5f, 271f)
                quadTo(532f, 245f, 483f, 245f)
                quadTo(445f, 245f, 414f, 266f)
                quadTo(383f, 287f, 372f, 321f)
                lineTo(417f, 339f)
                quadTo(425f, 319f, 443f, 306f)
                quadTo(461f, 293f, 483f, 293f)
                quadTo(509f, 293f, 524f, 307f)
                quadTo(539f, 321f, 539f, 344f)
                quadTo(539f, 361f, 531f, 374f)
                quadTo(523f, 387f, 503f, 405f)
                quadTo(486f, 421f, 476.5f, 431.5f)
                quadTo(467f, 442f, 463f, 452f)
                quadTo(459f, 461f, 457f, 474.5f)
                quadTo(455f, 488f, 455f, 511f)
                close()
                moveTo(480f, 801f)
                quadTo(613f, 680f, 676.5f, 581.5f)
                quadTo(740f, 483f, 740f, 408f)
                quadTo(740f, 290f, 664.5f, 215f)
                quadTo(589f, 140f, 480f, 140f)
                quadTo(371f, 140f, 295.5f, 215f)
                quadTo(220f, 290f, 220f, 408f)
                quadTo(220f, 483f, 285f, 581.5f)
                quadTo(350f, 680f, 480f, 801f)
                close()
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
                moveTo(480f, 400f)
                close()
            }
        }.build()
        return _NotListedLocation!!
    }

@Suppress("ObjectPropertyName")
private var _NotListedLocation: ImageVector? = null
