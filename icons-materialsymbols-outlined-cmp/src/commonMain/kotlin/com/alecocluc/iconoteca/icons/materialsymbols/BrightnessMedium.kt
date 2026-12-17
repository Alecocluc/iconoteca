package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BrightnessMedium: ImageVector
    get() {
        if (_BrightnessMedium != null) {
            return _BrightnessMedium!!
        }
        _BrightnessMedium = ImageVector.Builder(
            name = "BrightnessMedium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(481f, 931f)
                lineTo(346f, 800f)
                lineTo(160f, 800f)
                lineTo(160f, 614f)
                lineTo(26f, 480f)
                lineTo(160f, 346f)
                lineTo(160f, 160f)
                lineTo(346f, 160f)
                lineTo(481f, 26f)
                lineTo(614f, 160f)
                lineTo(800f, 160f)
                lineTo(800f, 346f)
                lineTo(934f, 480f)
                lineTo(800f, 614f)
                lineTo(800f, 800f)
                lineTo(614f, 800f)
                lineTo(481f, 931f)
                close()
                moveTo(481f, 674f)
                quadTo(562f, 674f, 619f, 616.95f)
                quadTo(676f, 559.89f, 676f, 478.95f)
                quadTo(676f, 398f, 618.96f, 341f)
                quadTo(561.92f, 284f, 481f, 284f)
                lineTo(481f, 674f)
                close()
                moveTo(481f, 847f)
                lineTo(588.92f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 589f)
                lineTo(849f, 480f)
                lineTo(740f, 371f)
                lineTo(740f, 220f)
                lineTo(589f, 220f)
                lineTo(481f, 111f)
                lineTo(371f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 371f)
                lineTo(111f, 480f)
                lineTo(220f, 589f)
                lineTo(220f, 740f)
                lineTo(370f, 740f)
                lineTo(481f, 847f)
                close()
                moveTo(480f, 479f)
                close()
            }
        }.build()
        return _BrightnessMedium!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessMedium: ImageVector? = null
