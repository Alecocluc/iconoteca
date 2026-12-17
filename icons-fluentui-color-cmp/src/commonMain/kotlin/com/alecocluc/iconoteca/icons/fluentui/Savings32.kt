package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Savings32: ImageVector
    get() {
        if (_Savings32 != null) {
            return _Savings32!!
        }
        _Savings32 = ImageVector.Builder(
            name = "Savings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.58f to Color(0xFFE869CE), 1f to Color(0xFFD7257D), center = Offset(10.5775f, 4.75f), radius = 27.3177f, tileMode = TileMode.Clamp),
            ) {
                moveTo(11.68f, 2.54f)
                curveTo(10.81f, 1.5f, 9f, 2.04f, 9f, 3.5f)
                verticalLineToRelative(4.36f)
                arcToRelative(9.52f, 9.52f, 0f, false, false, -4.3f, 5.02f)
                curveToRelative(-0.08f, 0.2f, -0.22f, 0.29f, -0.32f, 0.3f)
                arcTo(3f, 3f, 0f, false, false, 2f, 16.13f)
                verticalLineToRelative(1.76f)
                arcToRelative(3f, 3f, 0f, false, false, 2.38f, 2.93f)
                curveToRelative(0.1f, 0.02f, 0.24f, 0.12f, 0.31f, 0.31f)
                arcTo(9.52f, 9.52f, 0f, false, false, 9f, 26.14f)
                verticalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(2f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                horizontalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-2.85f)
                curveToRelative(1.86f, -1.88f, 3f, -4.34f, 3f, -7.15f)
                curveToRelative(0f, -6.53f, -6.02f, -11f, -13f, -11f)
                horizontalLineToRelative(-0.21f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -2.28f, -0.74f)
                curveToRelative(-0.77f, -0.49f, -1.65f, -1.3f, -2.83f, -2.72f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFB91D6B), 1f to Color(0xFF670938), center = Offset(9.8994f, 12.8101f), radius = 2.5419f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF9F1459)),
            ) {
                moveTo(13.88f, 9.21f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 2.34f, -0.97f)
                lineToRelative(11f, 4.54f)
                arcToRelative(1.8f, 1.8f, 0f, true, true, -1.36f, 3.32f)
                lineToRelative(-11f, -4.55f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -0.98f, -2.34f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFF8A69), 1f to Color(0xFFFFCD0F), start = Offset(26.11f, 14.16f), end = Offset(17.01f, 6.42f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24.32f, 15.46f)
                arcToRelative(5.97f, 5.97f, 0f, true, false, -7.83f, -3.23f)
                lineToRelative(7.83f, 3.23f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.67f to Color(0x00FB5937), 1f to Color(0xFFCD3E1D), start = Offset(23.78f, 4.64f), end = Offset(19.87f, 14.06f), tileMode = TileMode.Clamp),
                fillAlpha = 0.8f,
            ) {
                moveTo(24.32f, 15.46f)
                arcToRelative(5.97f, 5.97f, 0f, true, false, -7.83f, -3.23f)
                lineToRelative(7.83f, 3.23f)
                close()
            }
        }.build()
        return _Savings32!!
    }

@Suppress("ObjectPropertyName")
private var _Savings32: ImageVector? = null
