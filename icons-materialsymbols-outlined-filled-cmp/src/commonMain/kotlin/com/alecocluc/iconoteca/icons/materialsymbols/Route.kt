package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Route: ImageVector
    get() {
        if (_Route != null) {
            return _Route!!
        }
        _Route = ImageVector.Builder(
            name = "Route",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 794.5f)
                quadTo(200f, 749f, 200f, 685f)
                lineTo(200f, 336f)
                quadTo(165f, 323f, 142.5f, 294.5f)
                quadTo(120f, 266f, 120f, 230f)
                quadTo(120f, 184f, 152.5f, 152f)
                quadTo(185f, 120f, 230f, 120f)
                quadTo(276f, 120f, 308f, 152f)
                quadTo(340f, 184f, 340f, 230f)
                quadTo(340f, 266f, 317.5f, 294.5f)
                quadTo(295f, 323f, 260f, 336f)
                lineTo(260f, 685f)
                quadTo(260f, 724f, 287.5f, 752f)
                quadTo(315f, 780f, 355f, 780f)
                quadTo(396f, 780f, 423f, 752f)
                quadTo(450f, 724f, 450f, 685f)
                lineTo(450f, 275f)
                quadTo(450f, 210f, 495f, 165f)
                quadTo(540f, 120f, 605f, 120f)
                quadTo(670f, 120f, 715f, 165f)
                quadTo(760f, 210f, 760f, 275f)
                lineTo(760f, 624f)
                quadTo(795f, 637f, 817.5f, 665.5f)
                quadTo(840f, 694f, 840f, 730f)
                quadTo(840f, 775f, 808f, 807.5f)
                quadTo(776f, 840f, 730f, 840f)
                quadTo(685f, 840f, 652.5f, 807.5f)
                quadTo(620f, 775f, 620f, 730f)
                quadTo(620f, 694f, 642.5f, 665f)
                quadTo(665f, 636f, 700f, 624f)
                lineTo(700f, 275f)
                quadTo(700f, 235f, 672.5f, 207.5f)
                quadTo(645f, 180f, 605f, 180f)
                quadTo(565f, 180f, 537.5f, 207.5f)
                quadTo(510f, 235f, 510f, 275f)
                lineTo(510f, 685f)
                quadTo(510f, 749f, 465f, 794.5f)
                quadTo(420f, 840f, 355f, 840f)
                quadTo(290f, 840f, 245f, 794.5f)
                close()
            }
        }.build()
        return _Route!!
    }

@Suppress("ObjectPropertyName")
private var _Route: ImageVector? = null
