package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CorporateFare: ImageVector
    get() {
        if (_CorporateFare != null) {
            return _CorporateFare!!
        }
        _CorporateFare = ImageVector.Builder(
            name = "CorporateFare",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 120f)
                lineTo(470f, 120f)
                lineTo(470f, 285f)
                lineTo(880f, 285f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(410f, 780f)
                lineTo(410f, 675f)
                lineTo(140f, 675f)
                lineTo(140f, 780f)
                close()
                moveTo(140f, 615f)
                lineTo(410f, 615f)
                lineTo(410f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 615f)
                close()
                moveTo(140f, 450f)
                lineTo(410f, 450f)
                lineTo(410f, 345f)
                lineTo(140f, 345f)
                lineTo(140f, 450f)
                close()
                moveTo(140f, 285f)
                lineTo(410f, 285f)
                lineTo(410f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 285f)
                close()
                moveTo(470f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 345f)
                lineTo(470f, 345f)
                lineTo(470f, 780f)
                close()
                moveTo(550f, 510f)
                lineTo(550f, 450f)
                lineTo(715f, 450f)
                lineTo(715f, 510f)
                lineTo(550f, 510f)
                close()
                moveTo(550f, 675f)
                lineTo(550f, 615f)
                lineTo(715f, 615f)
                lineTo(715f, 675f)
                lineTo(550f, 675f)
                close()
            }
        }.build()
        return _CorporateFare!!
    }

@Suppress("ObjectPropertyName")
private var _CorporateFare: ImageVector? = null
