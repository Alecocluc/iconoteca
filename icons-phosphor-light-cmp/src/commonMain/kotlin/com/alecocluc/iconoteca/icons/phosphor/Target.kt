package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Target: ImageVector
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
                moveTo(220.06f, 84f)
                arcToRelative(102.06f, 102.06f, 0f, true, true, -24.31f, -32.27f)
                lineToRelative(24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.49f)
                lineToRelative(-96f, 96f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, -8.49f)
                lineToRelative(29.39f, -29.4f)
                arcToRelative(42f, 42f, 0f, true, false, 16.78f, 31.24f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, -0.68f)
                arcTo(54f, 54f, 0f, true, true, 161.7f, 85.83f)
                lineToRelative(25.54f, -25.55f)
                arcToRelative(89.91f, 89.91f, 0f, true, false, 22f, 28.93f)
                arcTo(6f, 6f, 0f, true, true, 220.06f, 84f)
                close()
            }
        }.build()
        return _Target!!
    }

@Suppress("ObjectPropertyName")
private var _Target: ImageVector? = null
