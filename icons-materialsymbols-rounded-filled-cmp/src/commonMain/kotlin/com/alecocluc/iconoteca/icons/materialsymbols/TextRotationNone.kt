package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextRotationNone: ImageVector
    get() {
        if (_TextRotationNone != null) {
            return _TextRotationNone!!
        }
        _TextRotationNone = ImageVector.Builder(
            name = "TextRotationNone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(726f, 764f)
                lineTo(190f, 764f)
                quadTo(177f, 764f, 168.5f, 755.5f)
                quadTo(160f, 747f, 160f, 734f)
                quadTo(160f, 721f, 168.5f, 712.5f)
                quadTo(177f, 704f, 190f, 704f)
                lineTo(726f, 704f)
                lineTo(695f, 673f)
                quadTo(686f, 664f, 686f, 652f)
                quadTo(686f, 640f, 695f, 631f)
                quadTo(704f, 622f, 716f, 622f)
                quadTo(728f, 622f, 737f, 631f)
                lineTo(819f, 713f)
                quadTo(828f, 722f, 828f, 734f)
                quadTo(828f, 746f, 819f, 755f)
                lineTo(737f, 837f)
                quadTo(728f, 846f, 716f, 846f)
                quadTo(704f, 846f, 695f, 837f)
                quadTo(686f, 828f, 686f, 816f)
                quadTo(686f, 804f, 695f, 795f)
                lineTo(726f, 764f)
                close()
                moveTo(384f, 438f)
                lineTo(347f, 543f)
                quadTo(344f, 551f, 337.5f, 555.5f)
                quadTo(331f, 560f, 323f, 560f)
                quadTo(309f, 560f, 301.5f, 549f)
                quadTo(294f, 538f, 299f, 525f)
                lineTo(443f, 138f)
                quadTo(446f, 130f, 453f, 125f)
                quadTo(460f, 120f, 469f, 120f)
                lineTo(490f, 120f)
                quadTo(499f, 120f, 506f, 125f)
                quadTo(513f, 130f, 516f, 138f)
                lineTo(660f, 526f)
                quadTo(665f, 539f, 657.5f, 549.5f)
                quadTo(650f, 560f, 636f, 560f)
                quadTo(628f, 560f, 621.5f, 555.5f)
                quadTo(615f, 551f, 612f, 543f)
                lineTo(575f, 438f)
                lineTo(384f, 438f)
                close()
                moveTo(400f, 394f)
                lineTo(560f, 394f)
                lineTo(482f, 172f)
                lineTo(478f, 172f)
                lineTo(400f, 394f)
                close()
            }
        }.build()
        return _TextRotationNone!!
    }

@Suppress("ObjectPropertyName")
private var _TextRotationNone: ImageVector? = null
