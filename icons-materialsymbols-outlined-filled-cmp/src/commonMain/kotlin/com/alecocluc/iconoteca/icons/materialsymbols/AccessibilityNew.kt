package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AccessibilityNew: ImageVector
    get() {
        if (_AccessibilityNew != null) {
            return _AccessibilityNew!!
        }
        _AccessibilityNew = ImageVector.Builder(
            name = "AccessibilityNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(428.5f, 204.5f)
                quadTo(407f, 183f, 407f, 153f)
                quadTo(407f, 123f, 428.5f, 101.5f)
                quadTo(450f, 80f, 480f, 80f)
                quadTo(510f, 80f, 531.5f, 101.5f)
                quadTo(553f, 123f, 553f, 153f)
                quadTo(553f, 183f, 531.5f, 204.5f)
                quadTo(510f, 226f, 480f, 226f)
                quadTo(450f, 226f, 428.5f, 204.5f)
                close()
                moveTo(373f, 880f)
                lineTo(373f, 347f)
                quadTo(305f, 342f, 241.5f, 333f)
                quadTo(178f, 324f, 120f, 310f)
                lineTo(135f, 250f)
                quadTo(220f, 270f, 304f, 278.5f)
                quadTo(388f, 287f, 480f, 287f)
                quadTo(572f, 287f, 656f, 278.5f)
                quadTo(740f, 270f, 825f, 250f)
                lineTo(840f, 310f)
                quadTo(782f, 324f, 718.5f, 333f)
                quadTo(655f, 342f, 587f, 347f)
                lineTo(587f, 880f)
                lineTo(527f, 880f)
                lineTo(527f, 620f)
                lineTo(433f, 620f)
                lineTo(433f, 880f)
                lineTo(373f, 880f)
                close()
            }
        }.build()
        return _AccessibilityNew!!
    }

@Suppress("ObjectPropertyName")
private var _AccessibilityNew: ImageVector? = null
