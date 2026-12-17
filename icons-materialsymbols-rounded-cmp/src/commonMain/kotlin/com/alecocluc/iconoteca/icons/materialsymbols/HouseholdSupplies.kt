package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HouseholdSupplies: ImageVector
    get() {
        if (_HouseholdSupplies != null) {
            return _HouseholdSupplies!!
        }
        _HouseholdSupplies = ImageVector.Builder(
            name = "HouseholdSupplies",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(300f, 880f)
                quadTo(276f, 880f, 258f, 862f)
                quadTo(240f, 844f, 240f, 820f)
                lineTo(240f, 635f)
                quadTo(240f, 554f, 264f, 478.5f)
                quadTo(288f, 403f, 342f, 329f)
                quadTo(297f, 331f, 268.5f, 301.5f)
                quadTo(240f, 272f, 240f, 232f)
                lineTo(240f, 184f)
                quadTo(240f, 139f, 274.5f, 110f)
                quadTo(309f, 81f, 351f, 85f)
                lineTo(728f, 125f)
                quadTo(744f, 127f, 752.5f, 140.5f)
                quadTo(761f, 154f, 761f, 165f)
                lineTo(761f, 251f)
                quadTo(761f, 268f, 752f, 278.5f)
                quadTo(743f, 289f, 728f, 291f)
                lineTo(684f, 295f)
                quadTo(692f, 336f, 712f, 370f)
                quadTo(732f, 404f, 758f, 429f)
                quadTo(767f, 438f, 769f, 450f)
                quadTo(771f, 462f, 765f, 473f)
                quadTo(758f, 484f, 746f, 486.5f)
                quadTo(734f, 489f, 725f, 481f)
                quadTo(688f, 450f, 661.5f, 400.5f)
                quadTo(635f, 351f, 624f, 301f)
                lineTo(547f, 310f)
                quadTo(555f, 370f, 578f, 423.5f)
                quadTo(601f, 477f, 637f, 534f)
                quadTo(656f, 563f, 665.5f, 600.5f)
                quadTo(675f, 638f, 675f, 674f)
                lineTo(675f, 820f)
                quadTo(675f, 844f, 657f, 862f)
                quadTo(639f, 880f, 615f, 880f)
                lineTo(300f, 880f)
                close()
                moveTo(301f, 184f)
                lineTo(301f, 232f)
                quadTo(301f, 252f, 316.5f, 262.5f)
                quadTo(332f, 273f, 349f, 270f)
                lineTo(701f, 233f)
                lineTo(701f, 182f)
                lineTo(349f, 145f)
                quadTo(332f, 143f, 316.5f, 153.5f)
                quadTo(301f, 164f, 301f, 184f)
                close()
                moveTo(300f, 820f)
                lineTo(615f, 820f)
                lineTo(615f, 674f)
                quadTo(615f, 647f, 608f, 619.5f)
                quadTo(601f, 592f, 587f, 568f)
                quadTo(546f, 499f, 523.5f, 446f)
                quadTo(501f, 393f, 487f, 316f)
                lineTo(419f, 323f)
                lineTo(388f, 367f)
                quadTo(343f, 430f, 321.5f, 495f)
                quadTo(300f, 560f, 300f, 635f)
                lineTo(300f, 820f)
                close()
                moveTo(300f, 820f)
                lineTo(615f, 820f)
                lineTo(300f, 820f)
                close()
            }
        }.build()
        return _HouseholdSupplies!!
    }

@Suppress("ObjectPropertyName")
private var _HouseholdSupplies: ImageVector? = null
