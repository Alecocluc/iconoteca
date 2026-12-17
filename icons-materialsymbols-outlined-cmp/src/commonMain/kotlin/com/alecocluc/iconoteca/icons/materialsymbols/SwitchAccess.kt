package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SwitchAccess: ImageVector
    get() {
        if (_SwitchAccess != null) {
            return _SwitchAccess!!
        }
        _SwitchAccess = ImageVector.Builder(
            name = "SwitchAccess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 675f)
                lineTo(285f, 285f)
                lineTo(675f, 285f)
                lineTo(675f, 675f)
                lineTo(285f, 675f)
                close()
                moveTo(345f, 615f)
                lineTo(615f, 615f)
                lineTo(615f, 345f)
                lineTo(345f, 345f)
                lineTo(345f, 615f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(180f, 615f)
                lineTo(180f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(180f, 285f)
                lineTo(180f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(285f, 840f)
                lineTo(285f, 780f)
                lineTo(345f, 780f)
                lineTo(345f, 840f)
                lineTo(285f, 840f)
                close()
                moveTo(285f, 180f)
                lineTo(285f, 120f)
                lineTo(345f, 120f)
                lineTo(345f, 180f)
                lineTo(285f, 180f)
                close()
                moveTo(615f, 840f)
                lineTo(615f, 780f)
                lineTo(675f, 780f)
                lineTo(675f, 840f)
                lineTo(615f, 840f)
                close()
                moveTo(615f, 180f)
                lineTo(615f, 120f)
                lineTo(675f, 120f)
                lineTo(675f, 180f)
                lineTo(615f, 180f)
                close()
                moveTo(780f, 675f)
                lineTo(780f, 615f)
                lineTo(840f, 615f)
                lineTo(840f, 675f)
                lineTo(780f, 675f)
                close()
                moveTo(780f, 345f)
                lineTo(780f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(780f, 345f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _SwitchAccess!!
    }

@Suppress("ObjectPropertyName")
private var _SwitchAccess: ImageVector? = null
