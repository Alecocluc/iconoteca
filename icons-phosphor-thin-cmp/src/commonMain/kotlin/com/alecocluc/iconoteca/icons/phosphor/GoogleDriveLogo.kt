package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GoogleDriveLogo: ImageVector
    get() {
        if (_GoogleDriveLogo != null) {
            return _GoogleDriveLogo!!
        }
        _GoogleDriveLogo = ImageVector.Builder(
            name = "GoogleDriveLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.19f, 153.86f)
                lineTo(165.74f, 41.64f)
                arcTo(11.94f, 11.94f, 0f, false, false, 155.56f, 36f)
                horizontalLineTo(100.43f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, -10.17f, 5.64f)
                lineToRelative(0f, 0f)
                lineTo(21.83f, 153.82f)
                arcToRelative(12f, 12f, 0f, false, false, -0.25f, 12.32f)
                lineTo(48.91f, 214f)
                arcTo(12f, 12f, 0f, false, false, 59.32f, 220f)
                horizontalLineTo(196.67f)
                arcTo(12f, 12f, 0f, false, false, 207.09f, 214f)
                lineToRelative(27.32f, -47.81f)
                arcTo(12f, 12f, 0f, false, false, 234.19f, 153.86f)
                close()
                moveTo(226.13f, 156f)
                horizontalLineTo(170.26f)
                lineToRelative(-37.6f, -62.67f)
                lineToRelative(27.39f, -45.65f)
                close()
                moveTo(95.06f, 156f)
                lineTo(128f, 101.11f)
                lineTo(160.93f, 156f)
                close()
                moveToRelative(70.67f, 8f)
                lineToRelative(28.8f, 48f)
                horizontalLineTo(61.47f)
                lineToRelative(28.79f, -48f)
                close()
                moveTo(128f, 85.56f)
                lineTo(103.06f, 44f)
                horizontalLineToRelative(49.87f)
                close()
                moveTo(95.94f, 47.68f)
                lineToRelative(27.39f, 45.65f)
                lineTo(85.74f, 156f)
                horizontalLineTo(29.87f)
                close()
                moveTo(29.58f, 164f)
                horizontalLineTo(80.94f)
                lineTo(54.63f, 207.85f)
                close()
                moveToRelative(171.79f, 43.85f)
                lineTo(175.06f, 164f)
                horizontalLineToRelative(51.36f)
                close()
            }
        }.build()
        return _GoogleDriveLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleDriveLogo: ImageVector? = null
