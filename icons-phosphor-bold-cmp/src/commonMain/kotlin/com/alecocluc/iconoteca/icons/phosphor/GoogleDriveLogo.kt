package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GoogleDriveLogo: ImageVector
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
                moveTo(241f, 149.65f)
                lineTo(172.59f, 37.51f)
                lineToRelative(-0.07f, -0.11f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, -17f, -9.4f)
                horizontalLineTo(100.44f)
                arcToRelative(19.85f, 19.85f, 0f, false, false, -17f, 9.4f)
                lineToRelative(-0.07f, 0.11f)
                lineTo(15f, 149.65f)
                arcToRelative(20f, 20f, 0f, false, false, -0.36f, 20.46f)
                lineTo(42f, 217.92f)
                arcTo(20f, 20f, 0f, false, false, 59.33f, 228f)
                horizontalLineTo(196.67f)
                arcTo(20f, 20f, 0f, false, false, 214f, 217.92f)
                lineToRelative(27.32f, -47.81f)
                arcTo(20f, 20f, 0f, false, false, 241f, 149.65f)
                close()
                moveTo(211.88f, 148f)
                horizontalLineTo(174.79f)
                lineTo(142f, 93.33f)
                lineToRelative(18.12f, -30.19f)
                close()
                moveTo(54.8f, 192f)
                lineTo(43.36f, 172f)
                horizontalLineTo(66.81f)
                close()
                moveToRelative(40f, -20f)
                horizontalLineToRelative(66.4f)
                lineToRelative(19.2f, 32f)
                horizontalLineTo(75.6f)
                close()
                moveToRelative(14.4f, -24f)
                lineTo(128f, 116.66f)
                lineTo(146.8f, 148f)
                close()
                moveToRelative(80f, 24f)
                horizontalLineToRelative(23.45f)
                lineTo(201.2f, 192f)
                close()
                moveTo(128f, 70f)
                lineTo(117.19f, 52f)
                horizontalLineToRelative(21.62f)
                close()
                moveTo(95.89f, 63.14f)
                lineTo(114f, 93.33f)
                lineTo(81.21f, 148f)
                horizontalLineTo(44.12f)
                close()
            }
        }.build()
        return _GoogleDriveLogo!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleDriveLogo: ImageVector? = null
