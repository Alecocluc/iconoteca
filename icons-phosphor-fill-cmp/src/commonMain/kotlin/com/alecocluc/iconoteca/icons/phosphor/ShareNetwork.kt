package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShareNetwork: ImageVector
    get() {
        if (_ShareNetwork != null) {
            return _ShareNetwork!!
        }
        _ShareNetwork = ImageVector.Builder(
            name = "ShareNetwork",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 200f)
                arcToRelative(36f, 36f, 0f, true, true, -69.85f, -12.25f)
                lineToRelative(-53f, -34.05f)
                arcToRelative(36f, 36f, 0f, true, true, 0f, -51.4f)
                lineToRelative(53f, -34f)
                arcToRelative(36.09f, 36.09f, 0f, true, true, 8.67f, 13.45f)
                lineToRelative(-53f, 34.05f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 24.5f)
                lineToRelative(53f, 34.05f)
                arcTo(36f, 36f, 0f, false, true, 212f, 200f)
                close()
            }
        }.build()
        return _ShareNetwork!!
    }

@Suppress("ObjectPropertyName")
private var _ShareNetwork: ImageVector? = null
