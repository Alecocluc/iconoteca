package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Percent: ImageVector
    get() {
        if (_Percent != null) {
            return _Percent!!
        }
        _Percent = ImageVector.Builder(
            name = "Percent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(289.9f, 420f)
                quadTo(236f, 420f, 198f, 381.9f)
                quadTo(160f, 343.8f, 160f, 289.9f)
                quadTo(160f, 236f, 198.1f, 198f)
                quadTo(236.2f, 160f, 290.1f, 160f)
                quadTo(344f, 160f, 382f, 198.1f)
                quadTo(420f, 236.2f, 420f, 290.1f)
                quadTo(420f, 344f, 381.9f, 382f)
                quadTo(343.8f, 420f, 289.9f, 420f)
                close()
                moveTo(289.88f, 360f)
                quadTo(319f, 360f, 339.5f, 339.62f)
                quadTo(360f, 319.24f, 360f, 290.12f)
                quadTo(360f, 261f, 339.62f, 240.5f)
                quadTo(319.24f, 220f, 290.12f, 220f)
                quadTo(261f, 220f, 240.5f, 240.38f)
                quadTo(220f, 260.76f, 220f, 289.88f)
                quadTo(220f, 319f, 240.38f, 339.5f)
                quadTo(260.76f, 360f, 289.88f, 360f)
                close()
                moveTo(669.9f, 800f)
                quadTo(616f, 800f, 578f, 761.9f)
                quadTo(540f, 723.8f, 540f, 669.9f)
                quadTo(540f, 616f, 578.1f, 578f)
                quadTo(616.2f, 540f, 670.1f, 540f)
                quadTo(724f, 540f, 762f, 578.1f)
                quadTo(800f, 616.2f, 800f, 670.1f)
                quadTo(800f, 724f, 761.9f, 762f)
                quadTo(723.8f, 800f, 669.9f, 800f)
                close()
                moveTo(719.5f, 719.62f)
                quadTo(740f, 699.24f, 740f, 670.12f)
                quadTo(740f, 641f, 719.62f, 620.5f)
                quadTo(699.24f, 600f, 670.12f, 600f)
                quadTo(641f, 600f, 620.5f, 620.38f)
                quadTo(600f, 640.76f, 600f, 669.88f)
                quadTo(600f, 699f, 620.38f, 719.5f)
                quadTo(640.76f, 740f, 669.88f, 740f)
                quadTo(699f, 740f, 719.5f, 719.62f)
                close()
                moveTo(172f, 758f)
                quadTo(172f, 746f, 181f, 737f)
                lineTo(737f, 181f)
                quadTo(746f, 172f, 758f, 172f)
                quadTo(770f, 172f, 779f, 181f)
                quadTo(788f, 190f, 788f, 202f)
                quadTo(788f, 214f, 779f, 223f)
                lineTo(223f, 779f)
                quadTo(214f, 788f, 202f, 788f)
                quadTo(190f, 788f, 181f, 779f)
                quadTo(172f, 770f, 172f, 758f)
                close()
            }
        }.build()
        return _Percent!!
    }

@Suppress("ObjectPropertyName")
private var _Percent: ImageVector? = null
