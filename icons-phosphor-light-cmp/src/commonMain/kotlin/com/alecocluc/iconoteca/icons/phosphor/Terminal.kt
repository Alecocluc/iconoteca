package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Terminal: ImageVector
    get() {
        if (_Terminal != null) {
            return _Terminal!!
        }
        _Terminal = ImageVector.Builder(
            name = "Terminal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 132.48f)
                lineToRelative(-72f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -8f, -9f)
                lineTo(103f, 128f)
                lineTo(36f, 68.49f)
                arcToRelative(6f, 6f, 0f, false, true, 8f, -9f)
                lineToRelative(72f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 9f)
                close()
                moveTo(216f, 186f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _Terminal!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal: ImageVector? = null
