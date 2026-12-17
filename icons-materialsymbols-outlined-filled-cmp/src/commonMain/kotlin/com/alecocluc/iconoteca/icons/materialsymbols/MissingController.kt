package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MissingController: ImageVector
    get() {
        if (_MissingController != null) {
            return _MissingController!!
        }
        _MissingController = ImageVector.Builder(
            name = "MissingController",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 154f)
                lineTo(157f, 111f)
                quadTo(238f, 50f, 316.5f, 25f)
                quadTo(395f, 0f, 480f, 0f)
                quadTo(565f, 0f, 643.5f, 25f)
                quadTo(722f, 50f, 803f, 111f)
                lineTo(760f, 154f)
                quadTo(697f, 106f, 629f, 83f)
                quadTo(561f, 60f, 480f, 60f)
                quadTo(399f, 60f, 331f, 83f)
                quadTo(263f, 106f, 200f, 154f)
                close()
                moveTo(326f, 287f)
                lineTo(283f, 244f)
                quadTo(322f, 214f, 371.5f, 197f)
                quadTo(421f, 180f, 480f, 180f)
                quadTo(539f, 180f, 588.5f, 197f)
                quadTo(638f, 214f, 677f, 244f)
                lineTo(634f, 287f)
                quadTo(603f, 266f, 563.5f, 253f)
                quadTo(524f, 240f, 480f, 240f)
                quadTo(436f, 240f, 396.5f, 253f)
                quadTo(357f, 266f, 326f, 287f)
                close()
                moveTo(378f, 918f)
                quadTo(336f, 876f, 336f, 816f)
                lineTo(336f, 504f)
                quadTo(336f, 444f, 378f, 402f)
                quadTo(420f, 360f, 480f, 360f)
                quadTo(540f, 360f, 582f, 402f)
                quadTo(624f, 444f, 624f, 504f)
                lineTo(624f, 816f)
                quadTo(624f, 876f, 582f, 918f)
                quadTo(540f, 960f, 480f, 960f)
                quadTo(420f, 960f, 378f, 918f)
                close()
                moveTo(545.5f, 569.5f)
                quadTo(572f, 543f, 572f, 504f)
                quadTo(572f, 465f, 545.5f, 438.5f)
                quadTo(519f, 412f, 480f, 412f)
                quadTo(441f, 412f, 414.5f, 438.5f)
                quadTo(388f, 465f, 388f, 504f)
                quadTo(388f, 543f, 414.5f, 569.5f)
                quadTo(441f, 596f, 480f, 596f)
                quadTo(519f, 596f, 545.5f, 569.5f)
                close()
            }
        }.build()
        return _MissingController!!
    }

@Suppress("ObjectPropertyName")
private var _MissingController: ImageVector? = null
