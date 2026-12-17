package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BikeScooter: ImageVector
    get() {
        if (_BikeScooter != null) {
            return _BikeScooter!!
        }
        _BikeScooter = ImageVector.Builder(
            name = "BikeScooter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 764f)
                lineTo(0f, 704f)
                lineTo(174f, 704f)
                quadTo(182f, 632f, 229.5f, 579.5f)
                quadTo(277f, 527f, 347f, 513f)
                lineTo(289f, 241f)
                lineTo(132f, 241f)
                lineTo(132f, 181f)
                lineTo(278f, 181f)
                quadTo(302f, 181f, 322.5f, 195f)
                quadTo(343f, 209f, 348f, 232f)
                lineTo(420f, 568f)
                lineTo(399f, 568f)
                quadTo(331f, 568f, 283f, 615.5f)
                quadTo(235f, 663f, 235f, 731f)
                lineTo(235f, 764f)
                lineTo(0f, 764f)
                close()
                moveTo(322f, 808f)
                quadTo(290f, 776f, 290f, 731f)
                quadTo(290f, 686f, 322f, 654f)
                quadTo(354f, 622f, 399f, 622f)
                quadTo(444f, 622f, 476f, 654f)
                quadTo(508f, 686f, 508f, 731f)
                quadTo(508f, 776f, 476f, 808f)
                quadTo(444f, 840f, 399f, 840f)
                quadTo(354f, 840f, 322f, 808f)
                close()
                moveTo(770f, 721f)
                quadTo(698f, 721f, 643f, 676.5f)
                quadTo(588f, 632f, 577f, 562f)
                lineTo(475f, 562f)
                lineTo(467f, 502f)
                lineTo(577f, 502f)
                quadTo(582f, 472f, 595f, 445f)
                quadTo(608f, 418f, 630f, 399f)
                lineTo(441f, 399f)
                lineTo(427f, 339f)
                lineTo(663f, 339f)
                lineTo(609f, 180f)
                lineTo(507f, 180f)
                lineTo(507f, 120f)
                lineTo(600f, 120f)
                quadTo(622f, 120f, 640.5f, 132f)
                quadTo(659f, 144f, 667f, 165f)
                lineTo(726f, 336f)
                lineTo(770f, 336f)
                quadTo(849f, 336f, 904.5f, 392f)
                quadTo(960f, 448f, 960f, 527f)
                quadTo(960f, 607f, 905f, 664f)
                quadTo(850f, 721f, 770f, 721f)
                close()
                moveTo(735f, 532f)
                lineTo(791f, 512f)
                lineTo(750f, 399f)
                lineTo(694f, 421f)
                lineTo(735f, 532f)
                close()
            }
        }.build()
        return _BikeScooter!!
    }

@Suppress("ObjectPropertyName")
private var _BikeScooter: ImageVector? = null
