package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Comment: ImageVector
    get() {
        if (_Comment != null) {
            return _Comment!!
        }
        _Comment = ImageVector.Builder(
            name = "Comment",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(512f, 240f)
                curveToRelative(0f, 132.5f, -114.6f, 240f, -256f, 240f)
                curveToRelative(-37.1f, 0f, -72.3f, -7.4f, -104.1f, -20.7f)
                lineTo(33.5f, 510.1f)
                curveToRelative(-9.4f, 4f, -20.2f, 1.7f, -27.1f, -5.8f)
                reflectiveCurveTo(-2f, 485.8f, 2.8f, 476.8f)
                lineToRelative(48.8f, -92.2f)
                curveTo(19.2f, 344.3f, 0f, 294.3f, 0f, 240f)
                curveTo(0f, 107.5f, 114.6f, 0f, 256f, 0f)
                reflectiveCurveTo(512f, 107.5f, 512f, 240f)
                close()
            }
        }.build()
        return _Comment!!
    }

@Suppress("ObjectPropertyName")
private var _Comment: ImageVector? = null
