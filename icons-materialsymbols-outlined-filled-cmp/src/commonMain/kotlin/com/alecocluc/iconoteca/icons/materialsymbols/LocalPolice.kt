package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocalPolice: ImageVector
    get() {
        if (_LocalPolice != null) {
            return _LocalPolice!!
        }
        _LocalPolice = ImageVector.Builder(
            name = "LocalPolice",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(374f, 598f)
                lineTo(480f, 520f)
                lineTo(583f, 598f)
                lineTo(540f, 472f)
                lineTo(646f, 396f)
                lineTo(518f, 396f)
                lineTo(480f, 271f)
                lineTo(442f, 396f)
                lineTo(314f, 396f)
                lineTo(418f, 472f)
                lineTo(374f, 598f)
                close()
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
            }
        }.build()
        return _LocalPolice!!
    }

@Suppress("ObjectPropertyName")
private var _LocalPolice: ImageVector? = null
