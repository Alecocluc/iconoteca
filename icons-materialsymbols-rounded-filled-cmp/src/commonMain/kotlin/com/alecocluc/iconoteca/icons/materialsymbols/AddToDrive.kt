package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AddToDrive: ImageVector
    get() {
        if (_AddToDrive != null) {
            return _AddToDrive!!
        }
        _AddToDrive = ImageVector.Builder(
            name = "AddToDrive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(264f, 840f)
                quadTo(216.35f, 840f, 175.51f, 816.55f)
                quadTo(134.67f, 793.09f, 111.34f, 752.05f)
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
                quadTo(432f, 120f, 479.5f, 120f)
                quadTo(527f, 120f, 567f, 143f)
                quadTo(607f, 166f, 631f, 207f)
                lineTo(683f, 295f)
                lineTo(594f, 450f)
                lineTo(186f, 450f)
                close()
                moveTo(740f, 800f)
                lineTo(650f, 800f)
                quadTo(637.25f, 800f, 628.63f, 791.32f)
                quadTo(620f, 782.65f, 620f, 769.82f)
                quadTo(620f, 757f, 628.63f, 748.5f)
                quadTo(637.25f, 740f, 650f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 650f)
                quadTo(740f, 637.25f, 748.68f, 628.62f)
                quadTo(757.35f, 620f, 770.18f, 620f)
                quadTo(783f, 620f, 791.5f, 628.62f)
                quadTo(800f, 637.25f, 800f, 650f)
                lineTo(800f, 740f)
                lineTo(890f, 740f)
                quadTo(902.75f, 740f, 911.38f, 748.68f)
                quadTo(920f, 757.35f, 920f, 770.18f)
                quadTo(920f, 783f, 911.38f, 791.5f)
                quadTo(902.75f, 800f, 890f, 800f)
                lineTo(800f, 800f)
                lineTo(800f, 890f)
                quadTo(800f, 902.75f, 791.32f, 911.37f)
                quadTo(782.65f, 920f, 769.82f, 920f)
                quadTo(757f, 920f, 748.5f, 911.37f)
                quadTo(740f, 902.75f, 740f, 890f)
                lineTo(740f, 800f)
                close()
                moveTo(586f, 582f)
                lineTo(718f, 354f)
                lineTo(808f, 510f)
                quadTo(747f, 502f, 689f, 520f)
                quadTo(631f, 538f, 586f, 582f)
                close()
            }
        }.build()
        return _AddToDrive!!
    }

@Suppress("ObjectPropertyName")
private var _AddToDrive: ImageVector? = null
