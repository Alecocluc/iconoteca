package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Target: ImageVector
    get() {
        if (_Target != null) {
            return _Target!!
        }
        _Target = ImageVector.Builder(
            name = "Target",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.26f, 90.4f)
                arcToRelative(108f, 108f, 0f, false, true, -177.63f, 114f)
                arcTo(108f, 108f, 0f, false, true, 195.41f, 43.63f)
                lineToRelative(20.1f, -20.11f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-96f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, -17f)
                lineToRelative(24f, -24f)
                arcToRelative(36f, 36f, 0f, true, false, 19.76f, 39.65f)
                arcToRelative(12f, 12f, 0f, false, true, 23.53f, 4.74f)
                arcToRelative(60f, 60f, 0f, true, true, -25.73f, -62f)
                lineTo(178.3f, 60.74f)
                arcToRelative(84f, 84f, 0f, true, false, 28.46f, 38f)
                arcToRelative(12f, 12f, 0f, true, true, 22.5f, -8.35f)
                close()
            }
        }.build()
        return _Target!!
    }

@Suppress("ObjectPropertyName")
private var _Target: ImageVector? = null
