package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ListNumbers: ImageVector
    get() {
        if (_ListNumbers != null) {
            return _ListNumbers!!
        }
        _ListNumbers = ImageVector.Builder(
            name = "ListNumbers",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 120f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 120f)
                close()
                moveToRelative(-8f, -72f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 216f, 176f)
                close()
                moveTo(43.58f, 55.16f)
                lineTo(48f, 52.94f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -11.58f, -7.16f)
                lineToRelative(-16f, 8f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, 14.32f)
                close()
                moveTo(79.77f, 156.72f)
                arcToRelative(23.73f, 23.73f, 0f, false, false, -9.6f, -15.95f)
                arcToRelative(24.86f, 24.86f, 0f, false, false, -34.11f, 4.7f)
                arcToRelative(23.63f, 23.63f, 0f, false, false, -3.57f, 6.46f)
                arcToRelative(8f, 8f, 0f, true, false, 15f, 5.47f)
                arcToRelative(7.84f, 7.84f, 0f, false, true, 1.18f, -2.13f)
                arcToRelative(8.76f, 8.76f, 0f, false, true, 12f, -1.59f)
                arcTo(7.91f, 7.91f, 0f, false, true, 63.93f, 159f)
                arcToRelative(7.64f, 7.64f, 0f, false, true, -1.57f, 5.78f)
                arcToRelative(1f, 1f, 0f, false, false, -0.08f, 0.11f)
                lineTo(33.59f, 203.21f)
                arcTo(8f, 8f, 0f, false, false, 40f, 216f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(56f)
                lineToRelative(19.08f, -25.53f)
                arcTo(23.47f, 23.47f, 0f, false, false, 79.77f, 156.72f)
                close()
            }
        }.build()
        return _ListNumbers!!
    }

@Suppress("ObjectPropertyName")
private var _ListNumbers: ImageVector? = null
