package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GoogleDriveLogo: ImageVector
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
                moveTo(235.9f, 152.82f)
                lineTo(167.43f, 40.58f)
                arcTo(13.91f, 13.91f, 0f, false, false, 155.56f, 34f)
                horizontalLineTo(100.43f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, -11.87f, 6.58f)
                lineToRelative(0f, 0.05f)
                lineTo(20.13f, 152.76f)
                arcToRelative(14f, 14f, 0f, false, false, -0.28f, 14.37f)
                lineTo(47.17f, 215f)
                arcTo(14f, 14f, 0f, false, false, 59.32f, 222f)
                horizontalLineTo(196.67f)
                arcTo(14f, 14f, 0f, false, false, 208.83f, 215f)
                lineToRelative(27.32f, -47.82f)
                arcTo(14f, 14f, 0f, false, false, 235.9f, 152.82f)
                close()
                moveTo(222.56f, 154f)
                horizontalLineTo(171.39f)
                lineTo(135f, 93.33f)
                lineToRelative(25.08f, -41.79f)
                close()
                moveToRelative(-124f, 0f)
                lineTo(128f, 105f)
                lineToRelative(29.4f, 49f)
                close()
                moveToRelative(66f, 12f)
                lineTo(191f, 210f)
                horizontalLineTo(65f)
                lineToRelative(26.4f, -44f)
                close()
                moveTo(128f, 81.67f)
                lineTo(106.6f, 46f)
                horizontalLineToRelative(42.8f)
                close()
                moveTo(95.93f, 51.54f)
                lineTo(121f, 93.33f)
                lineTo(84.6f, 154f)
                horizontalLineTo(33.43f)
                close()
                moveTo(33f, 166f)
                horizontalLineTo(77.4f)
                lineTo(54.67f, 203.89f)
                close()
                moveToRelative(168.3f, 37.89f)
                lineTo(178.59f, 166f)
                horizontalLineTo(223f)
                close()
            }
        }.build()
        return _GoogleDriveLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleDriveLogo: ImageVector? = null
