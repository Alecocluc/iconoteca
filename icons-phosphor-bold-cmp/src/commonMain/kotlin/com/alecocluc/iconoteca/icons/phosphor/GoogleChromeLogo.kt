package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GoogleChromeLogo: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 24f)
                arcToRelative(83.89f, 83.89f, 0f, false, true, 65.9f, 32f)
                horizontalLineTo(128f)
                arcToRelative(52.05f, 52.05f, 0f, false, false, -46.15f, 28.07f)
                lineTo(64.18f, 73.47f)
                arcTo(83.82f, 83.82f, 0f, false, true, 128f, 44f)
                close()
                moveToRelative(28f, 84f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 156f, 128f)
                close()
                moveTo(44f, 128f)
                arcToRelative(83.41f, 83.41f, 0f, false, true, 6f, -31.11f)
                lineTo(83f, 154f)
                curveToRelative(0.06f, 0.11f, 0.14f, 0.2f, 0.2f, 0.3f)
                arcTo(52f, 52f, 0f, false, false, 128f, 180f)
                quadToRelative(1.19f, 0f, 2.34f, -0.06f)
                lineToRelative(-17.68f, 30.63f)
                arcTo(84.12f, 84.12f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(96.05f, 83.12f)
                lineTo(173f, 154f)
                curveToRelative(0.09f, -0.15f, 0.16f, -0.3f, 0.24f, -0.46f)
                arcTo(51.81f, 51.81f, 0f, false, false, 171.78f, 100f)
                horizontalLineToRelative(35.4f)
                arcToRelative(83.95f, 83.95f, 0f, false, true, -67.13f, 111.12f)
                close()
            }
        }.build()
        return _GoogleChromeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleChromeLogo: ImageVector? = null
