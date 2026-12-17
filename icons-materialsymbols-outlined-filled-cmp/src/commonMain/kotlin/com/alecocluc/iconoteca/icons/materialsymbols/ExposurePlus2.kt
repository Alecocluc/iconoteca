package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExposurePlus2: ImageVector
    get() {
        if (_ExposurePlus2 != null) {
            return _ExposurePlus2!!
        }
        _ExposurePlus2 = ImageVector.Builder(
            name = "ExposurePlus2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 680f)
                lineTo(250f, 550f)
                lineTo(120f, 550f)
                lineTo(120f, 490f)
                lineTo(250f, 490f)
                lineTo(250f, 360f)
                lineTo(310f, 360f)
                lineTo(310f, 490f)
                lineTo(440f, 490f)
                lineTo(440f, 550f)
                lineTo(310f, 550f)
                lineTo(310f, 680f)
                lineTo(250f, 680f)
                close()
                moveTo(484f, 760f)
                lineTo(484f, 690f)
                lineTo(691f, 479f)
                quadTo(725f, 444f, 740.5f, 415f)
                quadTo(756f, 386f, 756f, 355f)
                quadTo(756f, 313f, 731f, 288.5f)
                quadTo(706f, 264f, 662f, 264f)
                quadTo(624f, 264f, 596f, 282.5f)
                quadTo(568f, 301f, 556f, 333f)
                lineTo(494f, 308f)
                quadTo(514f, 258f, 559.5f, 229f)
                quadTo(605f, 200f, 662f, 200f)
                quadTo(733f, 200f, 777.5f, 243f)
                quadTo(822f, 286f, 822f, 355f)
                quadTo(822f, 396f, 803f, 434f)
                quadTo(784f, 472f, 739f, 517f)
                lineTo(563f, 697f)
                lineTo(565f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 760f)
                lineTo(484f, 760f)
                close()
            }
        }.build()
        return _ExposurePlus2!!
    }

@Suppress("ObjectPropertyName")
private var _ExposurePlus2: ImageVector? = null
