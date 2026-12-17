package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.InHomeMode: ImageVector
    get() {
        if (_InHomeMode != null) {
            return _InHomeMode!!
        }
        _InHomeMode = ImageVector.Builder(
            name = "InHomeMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 447f)
                close()
                moveTo(220f, 800f)
                quadTo(195.25f, 800f, 177.63f, 782.37f)
                quadTo(160f, 764.75f, 160f, 740f)
                lineTo(160f, 400f)
                lineTo(100f, 446f)
                quadTo(90.39f, 454f, 78.2f, 452f)
                quadTo(66f, 450f, 58f, 439.63f)
                quadTo(50f, 430f, 51.94f, 417.81f)
                quadTo(53.89f, 405.62f, 64f, 398f)
                lineTo(444f, 107f)
                quadTo(452.08f, 101f, 461.27f, 98f)
                quadTo(470.45f, 95f, 480f, 95f)
                quadTo(489.55f, 95f, 498.73f, 98f)
                quadTo(507.92f, 101f, 516f, 107f)
                lineTo(897f, 398f)
                quadTo(907f, 406f, 908.5f, 418f)
                quadTo(910f, 430f, 902f, 440f)
                quadTo(894f, 450f, 882f, 452f)
                quadTo(870f, 454f, 860f, 446f)
                lineTo(480f, 155f)
                lineTo(220f, 354.33f)
                lineTo(220f, 740f)
                lineTo(382f, 740f)
                quadTo(395.08f, 740f, 403.54f, 748.68f)
                quadTo(412f, 757.35f, 412f, 770.18f)
                quadTo(412f, 783f, 403.38f, 791.5f)
                quadTo(394.75f, 800f, 382f, 800f)
                lineTo(220f, 800f)
                close()
                moveTo(600f, 866f)
                quadTo(595f, 864f, 590f, 859f)
                lineTo(477f, 746f)
                quadTo(468f, 737f, 468f, 725f)
                quadTo(468f, 713f, 477f, 704f)
                quadTo(486f, 695f, 498f, 695f)
                quadTo(510f, 695f, 519f, 704f)
                lineTo(611f, 796f)
                lineTo(817f, 591f)
                quadTo(826f, 582f, 838f, 582f)
                quadTo(850f, 582f, 859f, 591f)
                quadTo(868f, 600f, 868f, 612f)
                quadTo(868f, 624f, 859f, 633f)
                lineTo(632f, 859f)
                quadTo(627f, 864f, 621.87f, 866f)
                quadTo(616.73f, 868f, 610.87f, 868f)
                quadTo(605f, 868f, 600f, 866f)
                close()
            }
        }.build()
        return _InHomeMode!!
    }

@Suppress("ObjectPropertyName")
private var _InHomeMode: ImageVector? = null
