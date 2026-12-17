package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MarkerCircle: ImageVector
    get() {
        if (_MarkerCircle != null) {
            return _MarkerCircle!!
        }
        _MarkerCircle = ImageVector.Builder(
            name = "MarkerCircle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.71f, 57.29f)
                arcTo(100f, 100f, 0f, true, false, 57.29f, 198.71f)
                arcTo(100f, 100f, 0f, true, false, 198.71f, 57.29f)
                close()
                moveTo(84f, 208.83f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(32.83f)
                arcToRelative(92.25f, 92.25f, 0f, false, true, -88f, 0f)
                close()
                moveTo(108.15f, 140f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(100f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                close()
                moveToRelative(4.93f, -8f)
                lineToRelative(11f, -52.82f)
                arcToRelative(4f, 4f, 0f, false, true, 7.84f, 0f)
                lineToRelative(11f, 52.82f)
                close()
                moveToRelative(80f, 61.05f)
                arcTo(92.41f, 92.41f, 0f, false, true, 180f, 203.9f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-4f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-0.91f)
                lineTo(139.75f, 77.55f)
                arcToRelative(12f, 12f, 0f, false, false, -23.5f, 0f)
                lineTo(104.91f, 132f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(20f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(27.9f)
                arcToRelative(92.41f, 92.41f, 0f, false, true, -13f, -10.85f)
                arcToRelative(92f, 92f, 0f, true, true, 130.1f, 0f)
                close()
            }
        }.build()
        return _MarkerCircle!!
    }

@Suppress("ObjectPropertyName")
private var _MarkerCircle: ImageVector? = null
