package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaypalLogo: ImageVector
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
                moveTo(217f, 96f)
                arcToRelative(51.69f, 51.69f, 0f, false, false, -21f, -16f)
                arcToRelative(52f, 52f, 0f, false, false, -52f, -52f)
                horizontalLineTo(84f)
                arcToRelative(12f, 12f, 0f, false, false, -11.65f, 9.09f)
                lineToRelative(-36f, 144f)
                arcTo(12f, 12f, 0f, false, false, 48f, 196f)
                horizontalLineToRelative(31.5f)
                arcToRelative(10.6f, 10.6f, 0f, false, false, 1.14f, -0.06f)
                lineToRelative(-4.29f, 17.15f)
                arcTo(12f, 12f, 0f, false, false, 88f, 228f)
                horizontalLineToRelative(31.5f)
                arcToRelative(12f, 12f, 0f, false, false, 11.64f, -9.09f)
                lineToRelative(9f, -35.88f)
                arcToRelative(4f, 4f, 0f, false, true, 3.88f, -3f)
                horizontalLineToRelative(32f)
                arcToRelative(52f, 52f, 0f, false, false, 41f, -84f)
                close()
                moveTo(48f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -3.89f, -5f)
                lineToRelative(36f, -144f)
                arcTo(4f, 4f, 0f, false, true, 84f, 36f)
                horizontalLineToRelative(60f)
                arcToRelative(44f, 44f, 0f, false, true, 43.93f, 41.37f)
                arcTo(52.53f, 52.53f, 0f, false, false, 176f, 76f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -11.65f, 9.09f)
                lineTo(83.39f, 185f)
                arcToRelative(4f, 4f, 0f, false, true, -3.88f, 3f)
                close()
                moveTo(187.63f, 85.56f)
                arcToRelative(43f, 43f, 0f, false, true, -1f, 5.11f)
                arcTo(43.94f, 43.94f, 0f, false, true, 144f, 124f)
                horizontalLineTo(108f)
                arcToRelative(10.6f, 10.6f, 0f, false, false, -1.14f, 0.06f)
                lineToRelative(9.25f, -37f)
                arcTo(4f, 4f, 0f, false, true, 120f, 84f)
                horizontalLineToRelative(56f)
                arcTo(44.3f, 44.3f, 0f, false, true, 187.63f, 85.56f)
                close()
                moveToRelative(31f, 53.11f)
                arcTo(43.94f, 43.94f, 0f, false, true, 176f, 172f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -11.64f, 9.09f)
                lineToRelative(-9f, 35.88f)
                arcToRelative(4f, 4f, 0f, false, true, -3.88f, 3f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -3.89f, -5f)
                lineToRelative(20f, -80f)
                arcToRelative(4f, 4f, 0f, false, true, 3.89f, -3f)
                horizontalLineToRelative(36f)
                arcToRelative(51.92f, 51.92f, 0f, false, false, 50.44f, -39.39f)
                curveToRelative(0.35f, -1.39f, 0.62f, -2.79f, 0.85f, -4.19f)
                arcToRelative(44.08f, 44.08f, 0f, false, true, 23.39f, 50.25f)
                close()
            }
        }.build()
        return _PaypalLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PaypalLogo: ImageVector? = null
