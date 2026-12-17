package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SubdirectoryArrowRight: ImageVector
    get() {
        if (_SubdirectoryArrowRight != null) {
            return _SubdirectoryArrowRight!!
        }
        _SubdirectoryArrowRight = ImageVector.Builder(
            name = "SubdirectoryArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 797f)
                quadTo(535f, 785f, 544f, 776f)
                lineTo(685f, 635f)
                lineTo(260f, 635f)
                quadTo(235.25f, 635f, 217.63f, 617.37f)
                quadTo(200f, 599.75f, 200f, 575f)
                lineTo(200f, 190f)
                quadTo(200f, 177.25f, 208.68f, 168.62f)
                quadTo(217.35f, 160f, 230.18f, 160f)
                quadTo(243f, 160f, 251.5f, 168.62f)
                quadTo(260f, 177.25f, 260f, 190f)
                lineTo(260f, 575f)
                lineTo(686f, 575f)
                lineTo(546f, 435f)
                quadTo(537f, 426f, 537f, 413.5f)
                quadTo(537f, 401f, 545.61f, 392f)
                quadTo(555f, 383f, 567f, 382.5f)
                quadTo(579f, 382f, 588f, 391f)
                lineTo(779f, 582f)
                quadTo(784f, 587f, 786f, 592.13f)
                quadTo(788f, 597.27f, 788f, 603.13f)
                quadTo(788f, 609f, 786f, 614f)
                quadTo(784f, 619f, 779f, 624f)
                lineTo(587f, 818f)
                quadTo(577.93f, 827f, 565.47f, 827f)
                quadTo(553f, 827f, 544f, 818f)
                quadTo(535f, 809f, 535f, 797f)
                close()
            }
        }.build()
        return _SubdirectoryArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _SubdirectoryArrowRight: ImageVector? = null
