package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InHomeMode: ImageVector
    get() {
        if (_InHomeMode != null) {
            return _InHomeMode!!
        }
        _InHomeMode = ImageVector.Builder(
            name = "InHomeMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(611f, 796f)
                lineTo(817f, 591f)
                quadTo(826f, 582f, 838f, 582f)
                quadTo(850f, 582f, 859f, 591f)
                quadTo(868f, 600f, 868f, 612f)
                quadTo(868f, 624f, 859f, 633f)
                lineTo(632f, 859f)
                quadTo(627f, 864f, 622f, 866f)
                quadTo(617f, 868f, 611f, 868f)
                quadTo(605f, 868f, 600f, 866f)
                quadTo(595f, 864f, 590f, 859f)
                lineTo(477f, 746f)
                quadTo(468f, 737f, 468f, 725f)
                quadTo(468f, 713f, 477f, 704f)
                quadTo(486f, 695f, 498f, 695f)
                quadTo(510f, 695f, 519f, 704f)
                lineTo(611f, 796f)
                close()
                moveTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                lineTo(160f, 400f)
                lineTo(100f, 446f)
                quadTo(90f, 454f, 78f, 452f)
                quadTo(66f, 450f, 58f, 440f)
                quadTo(50f, 430f, 52f, 418f)
                quadTo(54f, 406f, 64f, 398f)
                lineTo(444f, 107f)
                quadTo(452f, 101f, 461f, 98f)
                quadTo(470f, 95f, 480f, 95f)
                quadTo(490f, 95f, 499f, 98f)
                quadTo(508f, 101f, 516f, 107f)
                lineTo(896f, 398f)
                quadTo(906f, 406f, 907f, 419f)
                quadTo(908f, 432f, 895f, 449f)
                quadTo(890f, 455f, 883f, 456.5f)
                quadTo(876f, 458f, 870f, 453f)
                lineTo(869f, 453f)
                lineTo(611f, 711f)
                lineTo(563f, 662f)
                quadTo(536f, 635f, 498f, 635f)
                quadTo(460f, 635f, 433f, 662f)
                quadTo(401f, 694f, 407f, 732.5f)
                quadTo(413f, 771f, 442f, 800f)
                lineTo(220f, 800f)
                close()
            }
        }.build()
        return _InHomeMode!!
    }

@Suppress("ObjectPropertyName")
private var _InHomeMode: ImageVector? = null
