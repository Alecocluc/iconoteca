package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Cheer: ImageVector
    get() {
        if (_Cheer != null) {
            return _Cheer!!
        }
        _Cheer = ImageVector.Builder(
            name = "Cheer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318f, 197f)
                lineTo(284f, 96f)
                lineTo(322f, 83f)
                lineTo(356f, 184f)
                lineTo(318f, 197f)
                close()
                moveTo(460f, 150f)
                lineTo(460f, 50f)
                lineTo(500f, 50f)
                lineTo(500f, 150f)
                lineTo(460f, 150f)
                close()
                moveTo(642f, 197f)
                lineTo(604f, 184f)
                lineTo(638f, 83f)
                lineTo(676f, 96f)
                lineTo(642f, 197f)
                close()
                moveTo(876f, 921f)
                lineTo(596f, 877f)
                lineTo(531f, 667f)
                lineTo(587f, 562f)
                lineTo(643f, 738f)
                lineTo(670f, 729f)
                lineTo(553f, 363f)
                lineTo(672f, 299f)
                lineTo(858f, 650f)
                lineTo(920f, 650f)
                lineTo(876f, 921f)
                close()
                moveTo(84f, 921f)
                lineTo(40f, 650f)
                lineTo(102f, 650f)
                lineTo(288f, 299f)
                lineTo(407f, 363f)
                lineTo(290f, 729f)
                lineTo(317f, 738f)
                lineTo(373f, 562f)
                lineTo(429f, 667f)
                lineTo(364f, 877f)
                lineTo(84f, 921f)
                close()
            }
        }.build()
        return _Cheer!!
    }

@Suppress("ObjectPropertyName")
private var _Cheer: ImageVector? = null
