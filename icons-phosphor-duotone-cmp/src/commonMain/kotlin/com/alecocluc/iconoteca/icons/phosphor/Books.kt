package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Books: ImageVector
    get() {
        if (_Books != null) {
            return _Books!!
        }
        _Books = ImageVector.Builder(
            name = "Books",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(48f, 72f)
                horizontalLineToRelative(64f)
                verticalLineTo(184f)
                horizontalLineTo(48f)
                close()
                moveTo(190.64f, 38.39f)
                arcToRelative(8f, 8f, 0f, false, false, -9.5f, -6.21f)
                lineToRelative(-46.81f, 10f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, -6.15f, 9.57f)
                lineTo(139.79f, 107f)
                lineToRelative(62.46f, -13.42f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.65f, 194.55f)
                lineTo(198.46f, 36.75f)
                arcToRelative(16f, 16f, 0f, false, false, -19f, -12.39f)
                lineTo(132.65f, 34.42f)
                arcToRelative(16.08f, 16.08f, 0f, false, false, -12.3f, 19f)
                lineToRelative(33.19f, 157.8f)
                arcTo(16f, 16f, 0f, false, false, 169.16f, 224f)
                arcToRelative(16.25f, 16.25f, 0f, false, false, 3.38f, -0.36f)
                lineToRelative(46.81f, -10.06f)
                arcTo(16.09f, 16.09f, 0f, false, false, 231.65f, 194.55f)
                close()
                moveTo(136f, 50.15f)
                curveToRelative(0f, -0.06f, 0f, -0.09f, 0f, -0.09f)
                lineToRelative(46.8f, -10f)
                lineToRelative(3.33f, 15.87f)
                lineTo(139.33f, 66f)
                close()
                moveToRelative(6.62f, 31.47f)
                lineToRelative(46.82f, -10.05f)
                lineToRelative(3.34f, 15.9f)
                lineTo(146f, 97.53f)
                close()
                moveToRelative(6.64f, 31.57f)
                lineToRelative(46.82f, -10.06f)
                lineToRelative(13.3f, 63.24f)
                lineToRelative(-46.82f, 10.06f)
                close()
                moveTo(216f, 197.94f)
                lineToRelative(-46.8f, 10f)
                lineToRelative(-3.33f, -15.87f)
                lineTo(212.67f, 182f)
                lineTo(216f, 197.85f)
                curveTo(216f, 197.91f, 216f, 197.94f, 216f, 197.94f)
                close()
                moveTo(104f, 32f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 104f, 32f)
                close()
                moveTo(56f, 48f)
                horizontalLineToRelative(48f)
                verticalLineTo(64f)
                horizontalLineTo(56f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(96f)
                horizontalLineTo(56f)
                close()
                moveToRelative(48f, 128f)
                horizontalLineTo(56f)
                verticalLineTo(192f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _Books!!
    }

@Suppress("ObjectPropertyName")
private var _Books: ImageVector? = null
