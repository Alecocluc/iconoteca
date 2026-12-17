package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Route: ImageVector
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
                moveTo(200f, 840f)
                lineTo(200f, 336.44f)
                quadTo(165f, 323f, 142.5f, 294.74f)
                quadTo(120f, 266.47f, 120f, 230.33f)
                quadTo(120f, 184f, 152.5f, 152f)
                quadTo(185f, 120f, 230.5f, 120f)
                quadTo(276f, 120f, 308f, 152.14f)
                quadTo(340f, 184.28f, 340f, 230.19f)
                quadTo(340f, 266f, 317.5f, 294.5f)
                quadTo(295f, 323f, 260f, 336f)
                lineTo(260f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 120f)
                lineTo(760f, 120f)
                lineTo(760f, 623.56f)
                quadTo(795f, 637f, 817.5f, 665.36f)
                quadTo(840f, 693.73f, 840f, 730f)
                quadTo(840f, 775f, 807.92f, 807.5f)
                quadTo(775.83f, 840f, 730f, 840f)
                quadTo(685f, 840f, 652.5f, 807.5f)
                quadTo(620f, 775f, 620f, 730f)
                quadTo(620f, 693.7f, 642.5f, 664.85f)
                quadTo(665f, 636f, 700f, 624f)
                lineTo(700f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 840f)
                lineTo(200f, 840f)
                close()
                moveTo(230.5f, 280f)
                quadTo(251f, 280f, 265.5f, 265f)
                quadTo(280f, 250f, 280f, 229.5f)
                quadTo(280f, 209f, 265.63f, 194.5f)
                quadTo(251.25f, 180f, 230f, 180f)
                quadTo(210f, 180f, 195f, 194.37f)
                quadTo(180f, 208.75f, 180f, 230f)
                quadTo(180f, 250f, 195f, 265f)
                quadTo(210f, 280f, 230.5f, 280f)
                close()
                moveTo(730.5f, 780f)
                quadTo(751f, 780f, 765.5f, 765f)
                quadTo(780f, 750f, 780f, 729.5f)
                quadTo(780f, 709f, 765.63f, 694.5f)
                quadTo(751.25f, 680f, 730f, 680f)
                quadTo(710f, 680f, 695f, 694.37f)
                quadTo(680f, 708.75f, 680f, 730f)
                quadTo(680f, 750f, 695f, 765f)
                quadTo(710f, 780f, 730.5f, 780f)
                close()
                moveTo(230f, 230f)
                close()
                moveTo(730f, 730f)
                close()
            }
        }.build()
        return _Route!!
    }

@Suppress("ObjectPropertyName")
private var _Route: ImageVector? = null
