package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GoogleChromeLogo: ImageVector
    get() {
        if (_GoogleChromeLogo != null) {
            return _GoogleChromeLogo!!
        }
        _GoogleChromeLogo = ImageVector.Builder(
            name = "GoogleChromeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(92.08f, 92.08f, 0f, false, true, 80.78f, 48f)
                horizontalLineTo(128f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -43.82f, 40.11f)
                lineTo(54.51f, 72.72f)
                arcTo(91.9f, 91.9f, 0f, false, true, 128f, 36f)
                close()
                moveToRelative(0f, 128f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 164f)
                close()
                moveTo(36f, 128f)
                arcTo(91.52f, 91.52f, 0f, false, true, 49.51f, 80.05f)
                lineTo(89.9f, 150f)
                curveToRelative(0f, 0.09f, 0.11f, 0.17f, 0.17f, 0.26f)
                arcToRelative(43.93f, 43.93f, 0f, false, false, 56.47f, 17.63f)
                lineToRelative(-29.7f, 51.43f)
                arcTo(92.13f, 92.13f, 0f, false, true, 36f, 128f)
                close()
                moveToRelative(92f, 92f)
                curveToRelative(-0.77f, 0f, -1.53f, 0f, -2.29f, 0f)
                lineToRelative(40.39f, -70f)
                arcToRelative(1.21f, 1.21f, 0f, false, false, 0.09f, -0.2f)
                arcTo(43.89f, 43.89f, 0f, false, false, 153.25f, 92f)
                horizontalLineToRelative(59.41f)
                arcTo(92f, 92f, 0f, false, true, 128f, 220f)
                close()
            }
        }.build()
        return _GoogleChromeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleChromeLogo: ImageVector? = null
