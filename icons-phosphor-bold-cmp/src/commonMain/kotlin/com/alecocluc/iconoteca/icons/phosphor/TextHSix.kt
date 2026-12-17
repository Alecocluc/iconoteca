package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextHSix: ImageVector
    get() {
        if (_TextHSix != null) {
            return _TextHSix!!
        }
        _TextHSix = ImageVector.Builder(
            name = "TextHSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(217.06f, 140.33f)
                lineToRelative(13.24f, -22.18f)
                arcToRelative(12f, 12f, 0f, true, false, -20.6f, -12.3f)
                lineToRelative(-32.25f, 54f)
                curveToRelative(-0.09f, 0.15f, -0.17f, 0.31f, -0.25f, 0.47f)
                arcToRelative(40f, 40f, 0f, true, false, 39.86f, -20f)
                close()
                moveTo(212f, 196f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 212f, 196f)
                close()
                moveTo(156f, 56f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(128f)
                horizontalLineTo(52f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(80f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _TextHSix!!
    }

@Suppress("ObjectPropertyName")
private var _TextHSix: ImageVector? = null
