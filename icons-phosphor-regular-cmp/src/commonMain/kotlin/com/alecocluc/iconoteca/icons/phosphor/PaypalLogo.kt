package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.PaypalLogo: ImageVector
    get() {
        if (_PaypalLogo != null) {
            return _PaypalLogo!!
        }
        _PaypalLogo = ImageVector.Builder(
            name = "PaypalLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.12f, 93.54f)
                arcToRelative(55.8f, 55.8f, 0f, false, false, -20.19f, -16.18f)
                arcTo(56f, 56f, 0f, false, false, 144f, 24f)
                horizontalLineTo(84f)
                arcTo(16f, 16f, 0f, false, false, 68.48f, 36.12f)
                lineToRelative(-36f, 144f)
                arcTo(16f, 16f, 0f, false, false, 48f, 200f)
                horizontalLineToRelative(27.5f)
                lineToRelative(-3f, 12.12f)
                arcTo(16f, 16f, 0f, false, false, 88f, 232f)
                horizontalLineToRelative(31.5f)
                arcTo(16f, 16f, 0f, false, false, 135f, 219.88f)
                lineTo(144f, 184f)
                horizontalLineToRelative(32f)
                arcToRelative(56f, 56f, 0f, false, false, 44.14f, -90.46f)
                close()
                moveTo(48f, 184f)
                lineTo(84f, 40f)
                horizontalLineToRelative(60f)
                arcToRelative(40f, 40f, 0f, false, true, 39.3f, 32.49f)
                arcTo(57f, 57f, 0f, false, false, 176f, 72f)
                horizontalLineTo(120f)
                arcToRelative(16f, 16f, 0f, false, false, -15.53f, 12.12f)
                lineTo(79.52f, 184f)
                horizontalLineTo(48f)
                close()
                moveTo(183f, 88.62f)
                curveToRelative(-0.08f, 0.36f, -0.15f, 0.72f, -0.24f, 1.08f)
                arcTo(39.94f, 39.94f, 0f, false, true, 144f, 120f)
                horizontalLineTo(112f)
                lineToRelative(8f, -32f)
                horizontalLineToRelative(56f)
                arcTo(40.07f, 40.07f, 0f, false, true, 183f, 88.62f)
                close()
                moveToRelative(31.76f, 49.08f)
                arcTo(39.94f, 39.94f, 0f, false, true, 176f, 168f)
                horizontalLineTo(144f)
                arcToRelative(16f, 16f, 0f, false, false, -15.52f, 12.12f)
                lineToRelative(-9f, 35.88f)
                horizontalLineTo(88f)
                lineToRelative(20f, -80f)
                horizontalLineToRelative(36f)
                arcToRelative(55.9f, 55.9f, 0f, false, false, 54f, -41.39f)
                arcToRelative(40.2f, 40.2f, 0f, false, true, 9.48f, 8.77f)
                arcTo(39.73f, 39.73f, 0f, false, true, 214.78f, 137.7f)
                close()
            }
        }.build()
        return _PaypalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PaypalLogo: ImageVector? = null
