package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ChevronDown: ImageVector
    get() {
        if (_ChevronDown != null) {
            return _ChevronDown!!
        }
        _ChevronDown = ImageVector.Builder(
            name = "ChevronDown",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.14598f, 5.85423f)
                lineTo(7.64598f, 10.3542f)
                curveTo(7.84098f, 10.5492f, 8.15798f, 10.5492f, 8.35298f, 10.3542f)
                lineTo(12.853f, 5.85423f)
                curveTo(13.048f, 5.65923f, 13.048f, 5.34223f, 12.853f, 5.14723f)
                curveTo(12.658f, 4.95223f, 12.341f, 4.95223f, 12.146f, 5.14723f)
                lineTo(7.99998f, 9.29323f)
                lineTo(3.85398f, 5.14723f)
                curveTo(3.65898f, 4.95223f, 3.34198f, 4.95223f, 3.14698f, 5.14723f)
                curveTo(2.95198f, 5.34223f, 2.95098f, 5.65923f, 3.14598f, 5.85423f)
                close()
            }
        }.build()
        return _ChevronDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDown: ImageVector? = null
