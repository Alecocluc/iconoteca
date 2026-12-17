package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ImageArrowUp: ImageVector
    get() {
        if (_ImageArrowUp != null) {
            return _ImageArrowUp!!
        }
        _ImageArrowUp = ImageVector.Builder(
            name = "ImageArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(574f, 120f)
                lineTo(574f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 432f)
                lineTo(840f, 432f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(236f, 683f)
                lineTo(725f, 683f)
                lineTo(578f, 487f)
                lineTo(446f, 658f)
                lineTo(353f, 531f)
                lineTo(236f, 683f)
                close()
                moveTo(744f, 376f)
                lineTo(744f, 195f)
                lineTo(670f, 268f)
                lineTo(628f, 226f)
                lineTo(774f, 80f)
                lineTo(920f, 226f)
                lineTo(878f, 268f)
                lineTo(804f, 195f)
                lineTo(804f, 376f)
                lineTo(744f, 376f)
                close()
            }
        }.build()
        return _ImageArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ImageArrowUp: ImageVector? = null
