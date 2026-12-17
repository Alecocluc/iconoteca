package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Mobile3: ImageVector
    get() {
        if (_Mobile3 != null) {
            return _Mobile3!!
        }
        _Mobile3 = ImageVector.Builder(
            name = "Mobile3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 267f)
                quadTo(800f, 281f, 800f, 299f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 885f, 740.5f, 902.5f)
                quadTo(723f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(370f, 780f)
                lineTo(588f, 780f)
                quadTo(601f, 780f, 609.5f, 771.5f)
                quadTo(618f, 763f, 618f, 750f)
                quadTo(618f, 737f, 609.5f, 728.5f)
                quadTo(601f, 720f, 588f, 720f)
                lineTo(370f, 720f)
                quadTo(357f, 720f, 348.5f, 728.5f)
                quadTo(340f, 737f, 340f, 750f)
                quadTo(340f, 763f, 348.5f, 771.5f)
                quadTo(357f, 780f, 370f, 780f)
                close()
            }
        }.build()
        return _Mobile3!!
    }

@Suppress("ObjectPropertyName")
private var _Mobile3: ImageVector? = null
