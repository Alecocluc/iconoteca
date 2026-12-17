package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Target: ImageVector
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
                moveTo(218.26f, 84.89f)
                arcToRelative(100.16f, 100.16f, 0f, true, true, -22.44f, -30.37f)
                lineToRelative(25.35f, -25.35f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineToRelative(-96f, 96f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(31f, -31f)
                arcToRelative(44f, 44f, 0f, true, false, 15.78f, 31.3f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, -0.46f)
                arcToRelative(52f, 52f, 0f, true, true, -18.1f, -36.51f)
                lineToRelative(28.34f, -28.33f)
                arcTo(92f, 92f, 0f, false, false, 63f, 193.05f)
                arcTo(92f, 92f, 0f, false, false, 211f, 88.33f)
                arcToRelative(4f, 4f, 0f, true, true, 7.22f, -3.44f)
                close()
            }
        }.build()
        return _Target!!
    }

@Suppress("ObjectPropertyName")
private var _Target: ImageVector? = null
