package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ChevronUp: ImageVector
    get() {
        if (_ChevronUp != null) {
            return _ChevronUp!!
        }
        _ChevronUp = ImageVector.Builder(
            name = "ChevronUp",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.14603f, 9.85423f)
                curveTo(3.34103f, 10.0492f, 3.65803f, 10.0492f, 3.85303f, 9.85423f)
                lineTo(7.99903f, 5.70823f)
                lineTo(12.145f, 9.85423f)
                curveTo(12.34f, 10.0492f, 12.657f, 10.0492f, 12.852f, 9.85423f)
                curveTo(13.047f, 9.65923f, 13.047f, 9.34223f, 12.852f, 9.14723f)
                lineTo(8.35203f, 4.64723f)
                curveTo(8.15703f, 4.45223f, 7.84003f, 4.45223f, 7.64503f, 4.64723f)
                lineTo(3.14503f, 9.14723f)
                curveTo(2.95003f, 9.34223f, 2.95103f, 9.65923f, 3.14603f, 9.85423f)
                close()
            }
        }.build()
        return _ChevronUp!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp: ImageVector? = null
