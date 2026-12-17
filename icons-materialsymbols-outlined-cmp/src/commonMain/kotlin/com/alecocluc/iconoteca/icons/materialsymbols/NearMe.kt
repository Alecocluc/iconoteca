package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NearMe: ImageVector
    get() {
        if (_NearMe != null) {
            return _NearMe!!
        }
        _NearMe = ImageVector.Builder(
            name = "NearMe",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(527f, 840f)
                lineTo(413f, 547f)
                lineTo(120f, 433f)
                lineTo(120f, 390f)
                lineTo(840f, 120f)
                lineTo(570f, 840f)
                lineTo(527f, 840f)
                close()
                moveTo(545f, 726f)
                lineTo(737f, 223f)
                lineTo(235f, 415f)
                lineTo(459f, 501f)
                lineTo(545f, 726f)
                close()
                moveTo(459f, 501f)
                close()
            }
        }.build()
        return _NearMe!!
    }

@Suppress("ObjectPropertyName")
private var _NearMe: ImageVector? = null
