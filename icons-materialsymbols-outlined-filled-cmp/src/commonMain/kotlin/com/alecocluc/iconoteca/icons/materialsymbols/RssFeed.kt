package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RssFeed: ImageVector
    get() {
        if (_RssFeed != null) {
            return _RssFeed!!
        }
        _RssFeed = ImageVector.Builder(
            name = "RssFeed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(142f, 817.96f)
                quadTo(120f, 795.91f, 120f, 764.96f)
                quadTo(120f, 734f, 142.04f, 712f)
                quadTo(164.09f, 690f, 195.04f, 690f)
                quadTo(226f, 690f, 248f, 712.04f)
                quadTo(270f, 734.09f, 270f, 765.04f)
                quadTo(270f, 796f, 247.96f, 818f)
                quadTo(225.91f, 840f, 194.96f, 840f)
                quadTo(164f, 840f, 142f, 817.96f)
                close()
                moveTo(710f, 840f)
                quadTo(710f, 717f, 664f, 610.5f)
                quadTo(618f, 504f, 537f, 423f)
                quadTo(456f, 342f, 349.42f, 296f)
                quadTo(242.85f, 250f, 120f, 250f)
                lineTo(120f, 160f)
                quadTo(262f, 160f, 385f, 213f)
                quadTo(508f, 266f, 601f, 359f)
                quadTo(694f, 452f, 747f, 575f)
                quadTo(800f, 698f, 800f, 840f)
                lineTo(710f, 840f)
                close()
                moveTo(452f, 840f)
                quadTo(452f, 770f, 426.2f, 708.52f)
                quadTo(400.4f, 647.04f, 355f, 600f)
                quadTo(310f, 553f, 249.97f, 526.5f)
                quadTo(189.95f, 500f, 120f, 500f)
                lineTo(120f, 410f)
                quadTo(209f, 410f, 285.5f, 443.5f)
                quadTo(362f, 477f, 419.14f, 535.92f)
                quadTo(476.29f, 594.85f, 509.14f, 672.92f)
                quadTo(542f, 751f, 542f, 840f)
                lineTo(452f, 840f)
                close()
            }
        }.build()
        return _RssFeed!!
    }

@Suppress("ObjectPropertyName")
private var _RssFeed: ImageVector? = null
