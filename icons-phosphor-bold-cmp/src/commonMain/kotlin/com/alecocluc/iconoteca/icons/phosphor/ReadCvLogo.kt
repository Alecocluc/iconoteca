package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ReadCvLogo: ImageVector
    get() {
        if (_ReadCvLogo != null) {
            return _ReadCvLogo!!
        }
        _ReadCvLogo = ImageVector.Builder(
            name = "ReadCvLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(211.48f, 35.32f)
                lineToRelative(-130.25f, -23f)
                arcTo(20f, 20f, 0f, false, false, 58.05f, 28.54f)
                lineToRelative(-29.75f, 169f)
                arcToRelative(20f, 20f, 0f, false, false, 16.22f, 23.16f)
                lineToRelative(130.25f, 23f)
                horizontalLineToRelative(0f)
                arcToRelative(20.1f, 20.1f, 0f, false, false, 3.52f, 0.31f)
                arcTo(20f, 20f, 0f, false, false, 198f, 227.46f)
                lineToRelative(29.75f, -169f)
                arcTo(20f, 20f, 0f, false, false, 211.48f, 35.32f)
                close()
                moveTo(175f, 219.36f)
                lineTo(52.63f, 197.75f)
                lineTo(81f, 36.64f)
                lineTo(203.37f, 58.25f)
                close()
                moveTo(91.9f, 67f)
                arcToRelative(12f, 12f, 0f, false, true, 13.9f, -9.73f)
                lineTo(173f, 69.14f)
                arcTo(12f, 12f, 0f, false, true, 171f, 93f)
                arcToRelative(12.59f, 12.59f, 0f, false, true, -2.1f, -0.18f)
                lineTo(101.63f, 80.9f)
                arcTo(12f, 12f, 0f, false, true, 91.9f, 67f)
                close()
                moveTo(85f, 106.39f)
                arcToRelative(12f, 12f, 0f, false, true, 13.91f, -9.73f)
                lineToRelative(67.22f, 11.88f)
                arcTo(12f, 12f, 0f, false, true, 164f, 132.35f)
                arcToRelative(12.5f, 12.5f, 0f, false, true, -2.1f, -0.18f)
                lineTo(94.69f, 120.29f)
                arcTo(12f, 12f, 0f, false, true, 85f, 106.39f)
                close()
                moveTo(78f, 145.78f)
                arcToRelative(12f, 12f, 0f, false, true, 13.9f, -9.73f)
                lineTo(125.54f, 142f)
                arcToRelative(12f, 12f, 0f, false, true, -2.07f, 23.82f)
                arcToRelative(11.63f, 11.63f, 0f, false, true, -2.1f, -0.19f)
                lineToRelative(-33.61f, -5.93f)
                arcTo(12f, 12f, 0f, false, true, 78f, 145.78f)
                close()
            }
        }.build()
        return _ReadCvLogo!!
    }

@Suppress("ObjectPropertyName")
private var _ReadCvLogo: ImageVector? = null
