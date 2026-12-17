package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatColorFill: ImageVector
    get() {
        if (_FormatColorFill != null) {
            return _FormatColorFill!!
        }
        _FormatColorFill = ImageVector.Builder(
            name = "FormatColorFill",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(255f, 43f)
                lineTo(298f, 0f)
                lineTo(645.69f, 347.69f)
                quadTo(669f, 371f, 669f, 404.63f)
                quadTo(669f, 438.25f, 646f, 461f)
                lineTo(468f, 639f)
                quadTo(445f, 662f, 414f, 662f)
                quadTo(383f, 662f, 360f, 639f)
                lineTo(182f, 461f)
                quadTo(159f, 438.23f, 159f, 404.56f)
                quadTo(159f, 370.9f, 182f, 348.12f)
                lineTo(371f, 159f)
                lineTo(255f, 43f)
                close()
                moveTo(414f, 202f)
                lineTo(215f, 401f)
                lineTo(613f, 401f)
                lineTo(414f, 202f)
                close()
                moveTo(701f, 657.85f)
                quadTo(680f, 636.7f, 680f, 607f)
                quadTo(680f, 589.65f, 688f, 569.83f)
                quadTo(696f, 550f, 710f, 529f)
                quadTo(718f, 516f, 729.5f, 501f)
                quadTo(741f, 486f, 752f, 473f)
                quadTo(763f, 486f, 774.5f, 501f)
                quadTo(786f, 516f, 794f, 529f)
                quadTo(808f, 550f, 816f, 569.83f)
                quadTo(824f, 589.65f, 824f, 607f)
                quadTo(824f, 636.7f, 802.79f, 657.85f)
                quadTo(781.58f, 679f, 751.79f, 679f)
                quadTo(722f, 679f, 701f, 657.85f)
                close()
                moveTo(80f, 961f)
                lineTo(80f, 840f)
                lineTo(880f, 840f)
                lineTo(880f, 961f)
                lineTo(80f, 961f)
                close()
            }
        }.build()
        return _FormatColorFill!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorFill: ImageVector? = null
