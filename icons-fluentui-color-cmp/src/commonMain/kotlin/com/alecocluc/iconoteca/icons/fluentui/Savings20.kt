package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Savings20: ImageVector
    get() {
        if (_Savings20 != null) {
            return _Savings20!!
        }
        _Savings20 = ImageVector.Builder(
            name = "Savings20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.58f to Color(0xFFE869CE), 1f to Color(0xFFD7257D), center = Offset(6.9f, 3.93f), radius = 15.2477f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9.83f, 4.08f)
                curveToRelative(3.93f, 0f, 8.11f, 2.22f, 8.17f, 6.23f)
                arcToRelative(7.42f, 7.42f, 0f, false, true, -2f, 4.77f)
                verticalLineToRelative(1.42f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.38f)
                curveToRelative(-0.62f, 0f, -1.12f, -0.5f, -1.12f, -1.12f)
                arcToRelative(0.12f, 0.12f, 0f, false, false, -0.12f, -0.11f)
                horizontalLineToRelative(-1.76f)
                arcToRelative(0.12f, 0.12f, 0f, false, false, -0.12f, 0.11f)
                curveTo(10f, 17.5f, 9.5f, 18f, 8.88f, 18f)
                horizontalLineTo(7.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 16.5f)
                verticalLineToRelative(-0.54f)
                arcToRelative(6.34f, 6.34f, 0f, false, true, -2.56f, -2.9f)
                curveToRelative(-0.07f, -0.17f, -0.2f, -0.27f, -0.33f, -0.3f)
                curveToRelative(-0.64f, -0.1f, -1.11f, -0.65f, -1.11f, -1.3f)
                verticalLineTo(9.95f)
                curveToRelative(0f, -0.63f, 0.45f, -1.17f, 1.08f, -1.27f)
                curveToRelative(0.11f, -0.02f, 0.24f, -0.13f, 0.3f, -0.3f)
                arcTo(5.2f, 5.2f, 0f, false, true, 6f, 5.47f)
                verticalLineTo(3.16f)
                curveToRelative(0f, -0.35f, 0.23f, -0.6f, 0.48f, -0.7f)
                curveToRelative(0.25f, -0.1f, 0.58f, -0.08f, 0.83f, 0.15f)
                curveToRelative(0.7f, 0.67f, 1.52f, 1.36f, 2.52f, 1.47f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFB91D6B), 1f to Color(0xFF670938), center = Offset(6.4502f, 8.4013f), radius = 1.2709f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7.5f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF9F1459)),
            ) {
                moveTo(8.83f, 6.33f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, 1.25f, -0.52f)
                lineToRelative(6.37f, 2.64f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.73f, 1.76f)
                lineTo(9.35f, 7.58f)
                arcToRelative(0.96f, 0.96f, 0f, false, true, -0.52f, -1.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(15.78f, 9.21f), end = Offset(10.27f, 4.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.7f, 9.8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -4.37f, -1.81f)
                lineToRelative(4.36f, 1.8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.67f to Color(0x00FB5937), 1f to Color(0xFFCD3E1D), start = Offset(14.42f, 3.4f), end = Offset(11.96f, 9.08f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(14.7f, 9.8f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -4.37f, -1.81f)
                lineToRelative(4.36f, 1.8f)
                close()
            }
        }.build()
        return _Savings20!!
    }

@Suppress("ObjectPropertyName")
private var _Savings20: ImageVector? = null
