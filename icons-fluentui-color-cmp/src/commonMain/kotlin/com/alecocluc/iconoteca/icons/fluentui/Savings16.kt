package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Savings16: ImageVector
    get() {
        if (_Savings16 != null) {
            return _Savings16!!
        }
        _Savings16 = ImageVector.Builder(
            name = "Savings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.58f to Color(0xFFE869CE), 1f to Color(0xFFD7257D), center = Offset(5.29f, 2.74f), radius = 13.2972f, tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 8.27f)
                arcToRelative(5.21f, 5.21f, 0f, false, true, -1.88f, 4.1f)
                lineToRelative(-0.12f, 0.09f)
                verticalLineToRelative(1.04f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 13.5f)
                verticalLineToRelative(-0.21f)
                arcToRelative(4.43f, 4.43f, 0f, false, true, -2.78f, -2.86f)
                arcToRelative(0.43f, 0.43f, 0f, false, false, -0.27f, -0.28f)
                arcTo(1.3f, 1.3f, 0f, false, true, 1f, 8.89f)
                verticalLineToRelative(-0.8f)
                curveToRelative(0f, -0.57f, 0.38f, -1.08f, 0.94f, -1.23f)
                curveToRelative(0.1f, -0.03f, 0.21f, -0.13f, 0.27f, -0.3f)
                arcToRelative(4.36f, 4.36f, 0f, false, true, 2.26f, -2.52f)
                verticalLineTo(2.16f)
                curveToRelative(0f, -0.35f, 0.23f, -0.6f, 0.48f, -0.7f)
                curveToRelative(0.24f, -0.1f, 0.58f, -0.09f, 0.82f, 0.15f)
                curveToRelative(0.26f, 0.24f, 0.59f, 0.52f, 0.94f, 0.76f)
                curveToRelative(0.37f, 0.23f, 0.71f, 0.39f, 0.99f, 0.41f)
                curveToRelative(3.38f, 0f, 7.3f, 1.7f, 7.3f, 5.49f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFB91D6B), 1f to Color(0xFF670938), center = Offset(4.4534f, 6.4129f), radius = 1.2709f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 6.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF9F1459)),
            ) {
                moveTo(6.94f, 4.73f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, 1.1f, -0.46f)
                lineToRelative(5.55f, 2.3f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, -0.64f, 1.54f)
                lineTo(7.4f, 5.81f)
                arcToRelative(0.83f, 0.83f, 0f, false, true, -0.46f, -1.08f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(12.97f, 7.63f), end = Offset(8.03f, 3.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.14f, 7.78f)
                arcToRelative(3f, 3f, 0f, true, false, -3.9f, -1.62f)
                lineToRelative(3.9f, 1.62f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.67f to Color(0x00FB5937), 1f to Color(0xFFCD3E1D), start = Offset(11.79f, 2.36f), end = Offset(9.49f, 7.42f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(12.14f, 7.78f)
                arcToRelative(3f, 3f, 0f, true, false, -3.9f, -1.62f)
                lineToRelative(3.9f, 1.62f)
                close()
            }
        }.build()
        return _Savings16!!
    }

@Suppress("ObjectPropertyName")
private var _Savings16: ImageVector? = null
