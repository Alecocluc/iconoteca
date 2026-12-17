package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Savings24: ImageVector
    get() {
        if (_Savings24 != null) {
            return _Savings24!!
        }
        _Savings24 = ImageVector.Builder(
            name = "Savings24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.58f to Color(0xFFE869CE), 1f to Color(0xFFD7257D), center = Offset(8.13f, 4.56f), radius = 18.9128f, tileMode = TileMode.Clamp),
            ) {
                moveTo(21.07f, 8.86f)
                curveToRelative(0.6f, 1f, 0.93f, 2.2f, 0.93f, 3.64f)
                arcToRelative(7.1f, 7.1f, 0f, false, true, -3f, 5.92f)
                verticalLineToRelative(1.83f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(16f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(9.75f)
                curveTo(8.78f, 22f, 8f, 21.22f, 8f, 20.25f)
                verticalLineToRelative(-0.68f)
                arcToRelative(7f, 7f, 0f, false, true, -2.53f, -1.54f)
                arcToRelative(9.86f, 9.86f, 0f, false, true, -1.6f, -2.13f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.33f, -0.26f)
                arcTo(1.84f, 1.84f, 0f, false, true, 2f, 13.83f)
                verticalLineToRelative(-1.75f)
                curveToRelative(0f, -0.85f, 0.6f, -1.57f, 1.44f, -1.7f)
                curveToRelative(0.09f, -0.02f, 0.22f, -0.1f, 0.28f, -0.29f)
                curveToRelative(0.19f, -0.58f, 0.56f, -1.43f, 1.25f, -2.12f)
                arcTo(7.94f, 7.94f, 0f, false, true, 7f, 6.52f)
                verticalLineTo(3.67f)
                curveToRelative(0f, -0.94f, 1.13f, -1.32f, 1.74f, -0.72f)
                curveToRelative(0.33f, 0.33f, 0.81f, 0.77f, 1.34f, 1.14f)
                curveToRelative(0.53f, 0.37f, 1.03f, 0.66f, 1.46f, 0.66f)
                curveToRelative(4.24f, 0f, 7.68f, 1.05f, 9.53f, 4.11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFB91D6B), 1f to Color(0xFF670938), center = Offset(7.5964f, 9.5371f), radius = 1.6946f, tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF9F1459)),
            ) {
                moveTo(10.55f, 6.5f)
                curveToRelative(0.25f, -0.61f, 0.95f, -0.9f, 1.57f, -0.65f)
                lineToRelative(7.37f, 3.05f)
                arcToRelative(1.2f, 1.2f, 0f, true, true, -0.91f, 2.22f)
                lineTo(11.2f, 8.07f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -0.65f, -1.57f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(18.75f, 9.82f), end = Offset(12.65f, 4.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.55f, 10.7f)
                arcToRelative(4f, 4f, 0f, true, false, -5.25f, -2.17f)
                lineToRelative(5.25f, 2.16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.67f to Color(0x00FB5937), 1f to Color(0xFFCD3E1D), start = Offset(17.19f, 3.44f), end = Offset(14.56f, 9.75f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(17.55f, 10.7f)
                arcToRelative(4f, 4f, 0f, true, false, -5.25f, -2.17f)
                lineToRelative(5.25f, 2.16f)
                close()
            }
        }.build()
        return _Savings24!!
    }

@Suppress("ObjectPropertyName")
private var _Savings24: ImageVector? = null
