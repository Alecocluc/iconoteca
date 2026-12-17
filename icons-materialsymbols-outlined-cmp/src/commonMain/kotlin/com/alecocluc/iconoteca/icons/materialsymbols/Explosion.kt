package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Explosion: ImageVector
    get() {
        if (_Explosion != null) {
            return _Explosion!!
        }
        _Explosion = ImageVector.Builder(
            name = "Explosion",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 735f)
                lineTo(555.86f, 659.56f)
                lineTo(660f, 659.56f)
                lineTo(660f, 556f)
                lineTo(736f, 480f)
                lineTo(660.1f, 404.1f)
                lineTo(660.1f, 299.9f)
                lineTo(555.9f, 299.9f)
                lineTo(480f, 224f)
                lineTo(404.1f, 299.9f)
                lineTo(299.9f, 299.9f)
                lineTo(299.9f, 404.1f)
                lineTo(224f, 480f)
                lineTo(300f, 555.86f)
                lineTo(300f, 660f)
                lineTo(402f, 660f)
                lineTo(480f, 735f)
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
                moveTo(481f, 479f)
                close()
            }
        }.build()
        return _Explosion!!
    }

@Suppress("ObjectPropertyName")
private var _Explosion: ImageVector? = null
