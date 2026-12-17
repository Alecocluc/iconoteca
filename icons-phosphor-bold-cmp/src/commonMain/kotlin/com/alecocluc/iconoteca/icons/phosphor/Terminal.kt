package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Terminal: ImageVector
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
                moveTo(120f, 137f)
                lineTo(48f, 201f)
                arcTo(12f, 12f, 0f, true, true, 32f, 183f)
                lineToRelative(61.91f, -55f)
                lineTo(32f, 73f)
                arcTo(12f, 12f, 0f, true, true, 48f, 55f)
                lineToRelative(72f, 64f)
                arcTo(12f, 12f, 0f, false, true, 120f, 137f)
                close()
                moveToRelative(96f, 43f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _Terminal!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal: ImageVector? = null
