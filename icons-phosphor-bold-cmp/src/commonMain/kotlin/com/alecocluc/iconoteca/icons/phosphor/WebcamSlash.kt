package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WebcamSlash: ImageVector
    get() {
        if (_WebcamSlash != null) {
            return _WebcamSlash!!
        }
        _WebcamSlash = ImageVector.Builder(
            name = "WebcamSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.88f, 207.93f)
                lineToRelative(-160f, -176f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(53.93f, 64.36f)
                arcTo(84f, 84f, 0f, false, false, 116f, 187.13f)
                verticalLineTo(196f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(195.42f)
                lineToRelative(3.7f, 4.07f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(68f, 104f)
                arcToRelative(59.84f, 59.84f, 0f, false, true, 3.52f, -20.29f)
                lineToRelative(12.91f, 14.2f)
                arcTo(44f, 44f, 0f, false, false, 128f, 148f)
                curveToRelative(0.64f, 0f, 1.28f, 0f, 1.92f, -0.05f)
                lineToRelative(12.9f, 14.19f)
                arcTo(60f, 60f, 0f, false, true, 68f, 104f)
                close()
                moveToRelative(72f, 92f)
                verticalLineToRelative(-8.87f)
                arcToRelative(84.41f, 84.41f, 0f, false, false, 20.42f, -5.63f)
                lineTo(173.6f, 196f)
                close()
                moveTo(88.89f, 42.35f)
                arcToRelative(12f, 12f, 0f, false, true, 6.37f, -15.73f)
                arcTo(84f, 84f, 0f, false, true, 201.91f, 143.94f)
                arcToRelative(12f, 12f, 0f, false, true, -10.56f, 6.29f)
                arcToRelative(11.84f, 11.84f, 0f, false, true, -5.7f, -1.45f)
                arcToRelative(12f, 12f, 0f, false, true, -4.84f, -16.26f)
                arcToRelative(60f, 60f, 0f, false, false, -76.19f, -83.8f)
                arcTo(12f, 12f, 0f, false, true, 88.89f, 42.35f)
                close()
                moveTo(172f, 103.64f)
                arcToRelative(12f, 12f, 0f, false, true, -11.9f, 12.1f)
                horizontalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -11.91f)
                arcTo(20f, 20f, 0f, false, false, 130.06f, 84.1f)
                arcToRelative(12f, 12f, 0f, true, true, 2.42f, -23.87f)
                arcTo(43.92f, 43.92f, 0f, false, true, 172f, 103.64f)
                close()
            }
        }.build()
        return _WebcamSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WebcamSlash: ImageVector? = null
