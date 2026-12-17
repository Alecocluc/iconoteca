package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WebcamSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(72f, 72f, 0f, true, false, 72f, 72f)
                arcTo(72f, 72f, 0f, false, false, 128f, 32f)
                close()
                moveToRelative(0f, 104f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                lineToRelative(-160f, -176f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(58.82f, 63.8f)
                arcTo(80f, 80f, 0f, false, false, 120f, 183.6f)
                verticalLineTo(200f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(197.19f)
                lineToRelative(4.89f, 5.38f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(64f, 104f)
                arcToRelative(63.65f, 63.65f, 0f, false, true, 6.26f, -27.62f)
                lineTo(88.68f, 96.64f)
                arcTo(40f, 40f, 0f, false, false, 128f, 144f)
                curveToRelative(1.2f, 0f, 2.39f, -0.06f, 3.58f, -0.17f)
                lineTo(150f, 164.11f)
                arcTo(64f, 64f, 0f, false, true, 64f, 104f)
                close()
                moveToRelative(72f, 96f)
                verticalLineTo(183.59f)
                arcToRelative(79.91f, 79.91f, 0f, false, false, 25.44f, -6.91f)
                lineTo(182.64f, 200f)
                close()
                moveTo(85.52f, 45.31f)
                arcToRelative(8f, 8f, 0f, false, true, 3f, -10.91f)
                arcToRelative(80f, 80f, 0f, false, true, 105f, 115.5f)
                arcToRelative(8f, 8f, 0f, true, true, -13.1f, -9.19f)
                arcToRelative(64f, 64f, 0f, false, false, -84f, -92.4f)
                arcTo(8f, 8f, 0f, false, true, 85.52f, 45.31f)
                close()
                moveToRelative(65.31f, 66.12f)
                arcTo(24f, 24f, 0f, false, false, 128f, 80f)
                arcToRelative(24.17f, 24.17f, 0f, false, false, -5.24f, 0.57f)
                arcTo(8f, 8f, 0f, true, true, 119.3f, 65f)
                arcTo(40f, 40f, 0f, false, true, 166f, 116.38f)
                arcToRelative(8f, 8f, 0f, false, true, -15.21f, -4.95f)
                close()
            }
        }.build()
        return _WebcamSlash!!
    }

@Suppress("ObjectPropertyName")
private var _WebcamSlash: ImageVector? = null
