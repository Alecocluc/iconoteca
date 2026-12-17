package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.AddToDrive: ImageVector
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
                moveTo(264f, 780f)
                lineTo(487f, 780f)
                lineTo(331f, 510f)
                lineTo(222f, 510f)
                lineTo(164f, 609f)
                quadTo(149f, 635f, 149f, 665.5f)
                quadTo(149f, 696f, 163.95f, 722.47f)
                quadTo(178.9f, 748.93f, 205.92f, 764.47f)
                quadTo(232.95f, 780f, 264f, 780f)
                close()
                moveTo(480f, 646f)
                lineTo(559f, 510f)
                lineTo(400f, 510f)
                lineTo(480f, 646f)
                close()
                moveTo(256f, 450f)
                lineTo(594f, 450f)
                lineTo(648f, 356f)
                lineTo(579f, 237f)
                quadTo(564f, 211f, 537.75f, 195.5f)
                quadTo(511.5f, 180f, 480f, 180f)
                quadTo(448.93f, 180f, 422.47f, 195f)
                quadTo(396f, 210f, 380f, 237f)
                lineTo(256f, 450f)
                close()
                moveTo(514f, 840f)
                lineTo(264f, 840f)
                quadTo(216.35f, 840f, 175.51f, 816.55f)
                quadTo(134.67f, 793.09f, 111.34f, 752.05f)
                quadTo(88f, 711f, 88f, 665f)
                quadTo(88f, 619f, 111f, 578f)
                lineTo(328f, 207f)
                quadTo(352f, 166f, 392f, 143f)
                quadTo(432f, 120f, 479.5f, 120f)
                quadTo(527f, 120f, 567.44f, 143.2f)
                quadTo(607.89f, 166.4f, 631f, 207f)
                lineTo(808f, 510f)
                quadTo(790.58f, 508.2f, 772.79f, 507.6f)
                quadTo(755f, 507f, 738f, 509f)
                lineTo(683f, 415f)
                lineTo(586f, 582f)
                quadTo(548f, 618f, 526.5f, 667f)
                quadTo(505f, 716f, 505f, 773f)
                quadTo(505f, 790f, 507f, 807f)
                quadTo(509f, 824f, 514f, 840f)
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
                moveTo(683f, 415f)
                close()
            }
        }.build()
        return _AddToDrive!!
    }

@Suppress("ObjectPropertyName")
private var _AddToDrive: ImageVector? = null
