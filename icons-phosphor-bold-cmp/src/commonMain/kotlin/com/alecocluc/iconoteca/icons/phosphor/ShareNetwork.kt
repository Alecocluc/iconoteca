package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShareNetwork: ImageVector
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
                moveTo(176f, 156f)
                arcToRelative(43.78f, 43.78f, 0f, false, false, -29.09f, 11f)
                lineTo(106.1f, 140.8f)
                arcToRelative(44.07f, 44.07f, 0f, false, false, 0f, -25.6f)
                lineTo(146.91f, 89f)
                arcToRelative(43.83f, 43.83f, 0f, true, false, -13f, -20.17f)
                lineTo(93.09f, 95f)
                arcToRelative(44f, 44f, 0f, true, false, 0f, 65.94f)
                lineTo(133.9f, 187.2f)
                arcTo(44f, 44f, 0f, true, false, 176f, 156f)
                close()
                moveToRelative(0f, -120f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 176f, 36f)
                close()
                moveTo(64f, 148f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 64f, 148f)
                close()
                moveToRelative(112f, 72f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 176f, 220f)
                close()
            }
        }.build()
        return _ShareNetwork!!
    }

@Suppress("ObjectPropertyName")
private var _ShareNetwork: ImageVector? = null
