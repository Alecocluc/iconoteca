package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.WallLamp: ImageVector
    get() {
        if (_WallLamp != null) {
            return _WallLamp!!
        }
        _WallLamp = ImageVector.Builder(
            name = "WallLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 600f)
                lineTo(180f, 600f)
                lineTo(180f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(307f, 460f)
                lineTo(733f, 460f)
                lineTo(649f, 180f)
                lineTo(391f, 180f)
                lineTo(307f, 460f)
                close()
                moveTo(307f, 460f)
                lineTo(733f, 460f)
                lineTo(307f, 460f)
                close()
                moveTo(220f, 750f)
                lineTo(220f, 690f)
                lineTo(490f, 690f)
                lineTo(490f, 520f)
                lineTo(226f, 520f)
                lineTo(346f, 120f)
                lineTo(694f, 120f)
                lineTo(814f, 520f)
                lineTo(550f, 520f)
                lineTo(550f, 750f)
                lineTo(220f, 750f)
                close()
            }
        }.build()
        return _WallLamp!!
    }

@Suppress("ObjectPropertyName")
private var _WallLamp: ImageVector? = null
