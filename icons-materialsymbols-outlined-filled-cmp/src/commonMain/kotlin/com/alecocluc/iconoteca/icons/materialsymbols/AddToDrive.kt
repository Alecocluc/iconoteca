package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddToDrive: ImageVector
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
                moveTo(740f, 920f)
                lineTo(740f, 800f)
                lineTo(620f, 800f)
                lineTo(620f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 620f)
                lineTo(800f, 620f)
                lineTo(800f, 740f)
                lineTo(920f, 740f)
                lineTo(920f, 800f)
                lineTo(800f, 800f)
                lineTo(800f, 920f)
                lineTo(740f, 920f)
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
