package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DriveExport: ImageVector
    get() {
        if (_DriveExport != null) {
            return _DriveExport!!
        }
        _DriveExport = ImageVector.Builder(
            name = "DriveExport",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(810f, 752f)
                lineTo(697f, 865f)
                quadTo(688f, 874f, 676f, 874f)
                quadTo(664f, 874f, 655f, 865f)
                quadTo(646f, 856f, 646f, 844f)
                quadTo(646f, 832f, 655f, 823f)
                lineTo(767f, 710f)
                lineTo(680f, 710f)
                quadTo(667f, 710f, 658.5f, 701.5f)
                quadTo(650f, 693f, 650f, 680f)
                quadTo(650f, 667f, 658.5f, 658.5f)
                quadTo(667f, 650f, 680f, 650f)
                lineTo(840f, 650f)
                quadTo(853f, 650f, 861.5f, 658.5f)
                quadTo(870f, 667f, 870f, 680f)
                lineTo(870f, 840f)
                quadTo(870f, 853f, 861.5f, 861.5f)
                quadTo(853f, 870f, 840f, 870f)
                quadTo(827f, 870f, 818.5f, 861.5f)
                quadTo(810f, 853f, 810f, 840f)
                lineTo(810f, 752f)
                close()
                moveTo(264f, 840f)
                quadTo(216f, 840f, 175.5f, 816.5f)
                quadTo(135f, 793f, 111f, 752f)
                quadTo(88f, 711f, 87.5f, 665f)
                quadTo(87f, 619f, 111f, 578f)
                lineTo(151f, 510f)
                lineTo(331f, 510f)
                lineTo(522f, 840f)
                lineTo(264f, 840f)
                close()
                moveTo(186f, 450f)
                lineTo(328f, 207f)
                quadTo(352f, 166f, 392f, 143f)
                quadTo(432f, 120f, 480f, 120f)
                quadTo(527f, 120f, 567f, 143f)
                quadTo(607f, 166f, 631f, 207f)
                lineTo(683f, 295f)
                lineTo(594f, 450f)
                lineTo(186f, 450f)
                close()
                moveTo(586f, 582f)
                lineTo(718f, 354f)
                lineTo(808f, 510f)
                quadTo(747f, 502f, 689f, 520f)
                quadTo(631f, 538f, 586f, 582f)
                close()
            }
        }.build()
        return _DriveExport!!
    }

@Suppress("ObjectPropertyName")
private var _DriveExport: ImageVector? = null
