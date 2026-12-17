package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.StackOverflowLogo: ImageVector
    get() {
        if (_StackOverflowLogo != null) {
            return _StackOverflowLogo!!
        }
        _StackOverflowLogo = ImageVector.Builder(
            name = "StackOverflowLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 151.67f)
                verticalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 208f, 228f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 36f, 216f)
                verticalLineTo(151.67f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                verticalLineTo(203.9f)
                horizontalLineTo(196f)
                verticalLineTo(151.67f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                close()
                moveTo(88f, 183.81f)
                horizontalLineToRelative(80f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, 0f, -24.11f)
                horizontalLineTo(88f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, 0f, 24.11f)
                close()
                moveTo(96.2f, 113f)
                lineToRelative(75.17f, 27.49f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 8.21f, -22.66f)
                lineTo(104.41f, 90.35f)
                arcTo(12f, 12f, 0f, false, false, 96.2f, 113f)
                close()
                moveTo(128f, 49.29f)
                lineToRelative(61.29f, 51.64f)
                arcToRelative(12f, 12f, 0f, false, false, 16.9f, -1.48f)
                arcToRelative(12.09f, 12.09f, 0f, false, false, -1.48f, -17f)
                lineTo(143.44f, 30.82f)
                arcToRelative(12f, 12f, 0f, false, false, -16.91f, 1.49f)
                arcTo(12.1f, 12.1f, 0f, false, false, 128f, 49.29f)
                close()
            }
        }.build()
        return _StackOverflowLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StackOverflowLogo: ImageVector? = null
