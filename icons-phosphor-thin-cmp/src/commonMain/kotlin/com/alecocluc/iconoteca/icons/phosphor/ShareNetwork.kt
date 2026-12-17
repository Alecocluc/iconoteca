package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShareNetwork: ImageVector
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
                moveTo(176f, 164f)
                arcToRelative(36f, 36f, 0f, false, false, -27.92f, 13.3f)
                lineTo(96.25f, 144f)
                arcToRelative(35.92f, 35.92f, 0f, false, false, 0f, -32f)
                lineTo(148.08f, 78.7f)
                arcTo(35.93f, 35.93f, 0f, true, false, 143.75f, 72f)
                lineTo(91.92f, 105.3f)
                arcToRelative(36f, 36f, 0f, true, false, 0f, 45.4f)
                lineTo(143.75f, 184f)
                arcTo(36f, 36f, 0f, true, false, 176f, 164f)
                close()
                moveToRelative(0f, -136f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 176f, 28f)
                close()
                moveTo(64f, 156f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 64f, 156f)
                close()
                moveToRelative(112f, 72f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 176f, 228f)
                close()
            }
        }.build()
        return _ShareNetwork!!
    }

@Suppress("ObjectPropertyName")
private var _ShareNetwork: ImageVector? = null
