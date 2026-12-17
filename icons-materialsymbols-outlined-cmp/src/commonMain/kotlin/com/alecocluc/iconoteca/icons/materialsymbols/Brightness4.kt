package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Brightness4: ImageVector
    get() {
        if (_Brightness4 != null) {
            return _Brightness4!!
        }
        _Brightness4 = ImageVector.Builder(
            name = "Brightness4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(490f, 674f)
                quadTo(571f, 674f, 628f, 617f)
                quadTo(685f, 560f, 685f, 479f)
                quadTo(685f, 398f, 628f, 341f)
                quadTo(571f, 284f, 490f, 284f)
                quadTo(470f, 284f, 450f, 288.5f)
                quadTo(430f, 293f, 411f, 302f)
                quadTo(463f, 326f, 494f, 374f)
                quadTo(525f, 422f, 525f, 479f)
                quadTo(525f, 536f, 494f, 584f)
                quadTo(463f, 632f, 411f, 657f)
                quadTo(430f, 665f, 450f, 669.5f)
                quadTo(470f, 674f, 490f, 674f)
                close()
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
                moveTo(481f, 847f)
                lineTo(589f, 740f)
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
                moveTo(481f, 479f)
                close()
            }
        }.build()
        return _Brightness4!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness4: ImageVector? = null
