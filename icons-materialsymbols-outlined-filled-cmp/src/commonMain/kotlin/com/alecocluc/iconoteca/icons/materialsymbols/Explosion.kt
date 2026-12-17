package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Explosion: ImageVector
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
                lineTo(556f, 660f)
                lineTo(660f, 660f)
                lineTo(660f, 556f)
                lineTo(736f, 480f)
                lineTo(660f, 404f)
                lineTo(660f, 300f)
                lineTo(556f, 300f)
                lineTo(480f, 224f)
                lineTo(404f, 300f)
                lineTo(300f, 300f)
                lineTo(300f, 404f)
                lineTo(224f, 480f)
                lineTo(300f, 556f)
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
            }
        }.build()
        return _Explosion!!
    }

@Suppress("ObjectPropertyName")
private var _Explosion: ImageVector? = null
