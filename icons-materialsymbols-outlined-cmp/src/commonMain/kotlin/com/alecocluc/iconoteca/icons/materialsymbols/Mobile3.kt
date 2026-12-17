package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Mobile3: ImageVector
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
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(370f, 780f)
                lineTo(588f, 780f)
                quadTo(600.75f, 780f, 609.38f, 771.32f)
                quadTo(618f, 762.65f, 618f, 749.82f)
                quadTo(618f, 737f, 609.38f, 728.5f)
                quadTo(600.75f, 720f, 588f, 720f)
                lineTo(370f, 720f)
                quadTo(357.25f, 720f, 348.63f, 728.68f)
                quadTo(340f, 737.35f, 340f, 750.18f)
                quadTo(340f, 763f, 348.63f, 771.5f)
                quadTo(357.25f, 780f, 370f, 780f)
                close()
            }
        }.build()
        return _Mobile3!!
    }

@Suppress("ObjectPropertyName")
private var _Mobile3: ImageVector? = null
