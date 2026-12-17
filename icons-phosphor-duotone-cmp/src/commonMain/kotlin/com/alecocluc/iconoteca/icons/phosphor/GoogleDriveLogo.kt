package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GoogleDriveLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(24f, 160f)
                horizontalLineTo(88f)
                lineTo(55.12f, 214.8f)
                arcTo(7.91f, 7.91f, 0f, false, true, 52.38f, 212f)
                lineTo(25.05f, 164.15f)
                arcTo(8f, 8f, 0f, false, true, 24f, 160f)
                close()
                moveToRelative(144f, 0f)
                lineToRelative(32.88f, 54.8f)
                arcToRelative(7.91f, 7.91f, 0f, false, false, 2.74f, -2.83f)
                lineToRelative(27.32f, -47.82f)
                arcTo(8f, 8f, 0f, false, false, 232f, 160f)
                close()
                moveTo(100.43f, 40f)
                arcToRelative(8.06f, 8.06f, 0f, false, false, -3.84f, 1f)
                lineTo(128f, 93.33f)
                lineTo(159.41f, 41f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, -3.85f, -1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(237.6f, 151.78f)
                lineTo(169.13f, 39.52f)
                arcTo(15.91f, 15.91f, 0f, false, false, 155.56f, 32f)
                horizontalLineTo(100.43f)
                arcToRelative(15.89f, 15.89f, 0f, false, false, -13.56f, 7.52f)
                lineToRelative(-0.05f, 0.07f)
                lineTo(18.44f, 151.7f)
                arcToRelative(16f, 16f, 0f, false, false, -0.33f, 16.42f)
                lineToRelative(27.32f, 47.82f)
                arcTo(16f, 16f, 0f, false, false, 59.32f, 224f)
                horizontalLineTo(196.67f)
                arcToRelative(16f, 16f, 0f, false, false, 13.89f, -8.06f)
                lineToRelative(27.32f, -47.82f)
                arcTo(15.91f, 15.91f, 0f, false, false, 237.6f, 151.78f)
                close()
                moveTo(219f, 152f)
                horizontalLineTo(172.52f)
                lineTo(137.33f, 93.33f)
                lineToRelative(22.75f, -37.92f)
                close()
                moveToRelative(-116.87f, 0f)
                lineTo(128f, 108.88f)
                lineTo(153.87f, 152f)
                close()
                moveToRelative(61.34f, 16f)
                lineToRelative(24f, 40f)
                horizontalLineTo(68.53f)
                lineToRelative(24f, -40f)
                close()
                moveTo(128f, 77.78f)
                lineTo(110.12f, 48f)
                lineToRelative(35.78f, -0.05f)
                close()
                moveTo(95.91f, 55.41f)
                lineToRelative(22.76f, 37.92f)
                lineTo(83.47f, 152f)
                horizontalLineTo(37f)
                close()
                moveTo(36.54f, 168f)
                horizontalLineTo(73.87f)
                lineTo(54.72f, 199.92f)
                close()
                moveToRelative(164.74f, 31.93f)
                lineTo(182.12f, 168f)
                horizontalLineToRelative(37.41f)
                close()
            }
        }.build()
        return _GoogleDriveLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleDriveLogo: ImageVector? = null
