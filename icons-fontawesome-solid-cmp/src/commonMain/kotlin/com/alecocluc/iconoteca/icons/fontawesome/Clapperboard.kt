package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Clapperboard: ImageVector
    get() {
        if (_Clapperboard != null) {
            return _Clapperboard!!
        }
        _Clapperboard = ImageVector.Builder(
            name = "Clapperboard",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 64f)
                curveToRelative(2f, 0f, 3.9f, 0.1f, 5.8f, 0.3f)
                lineToRelative(-95.7f, 95.7f)
                lineToRelative(67.9f, 0f)
                lineToRelative(72f, -72f)
                curveToRelative(8.8f, 11f, 14f, 24.9f, 14f, 40f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(70.1f, 0f)
                lineToRelative(-96f, 96f)
                lineToRelative(67.9f, 0f)
                lineToRelative(95f, -95f)
                lineToRelative(1f, -1f)
                lineToRelative(92.1f, 0f)
                lineToRelative(-96f, 96f)
                lineToRelative(67.9f, 0f)
                lineToRelative(95f, -95f)
                lineToRelative(1f, -1f)
                lineToRelative(86.1f, 0f)
                close()
            }
        }.build()
        return _Clapperboard!!
    }

@Suppress("ObjectPropertyName")
private var _Clapperboard: ImageVector? = null
