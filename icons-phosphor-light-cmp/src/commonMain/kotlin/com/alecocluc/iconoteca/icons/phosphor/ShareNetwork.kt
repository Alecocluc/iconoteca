package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShareNetwork: ImageVector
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
                moveTo(176f, 162f)
                arcToRelative(37.91f, 37.91f, 0f, false, false, -28.3f, 12.67f)
                lineTo(98.8f, 143.24f)
                arcToRelative(37.89f, 37.89f, 0f, false, false, 0f, -30.48f)
                lineToRelative(48.9f, -31.43f)
                arcToRelative(38f, 38f, 0f, true, false, -6.5f, -10.09f)
                lineTo(92.3f, 102.67f)
                arcToRelative(38f, 38f, 0f, true, false, 0f, 50.66f)
                lineToRelative(48.9f, 31.43f)
                arcTo(38f, 38f, 0f, true, false, 176f, 162f)
                close()
                moveToRelative(0f, -132f)
                arcToRelative(26f, 26f, 0f, true, true, -26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 176f, 30f)
                close()
                moveTo(64f, 154f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 64f, 154f)
                close()
                moveToRelative(112f, 72f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 176f, 226f)
                close()
            }
        }.build()
        return _ShareNetwork!!
    }

@Suppress("ObjectPropertyName")
private var _ShareNetwork: ImageVector? = null
