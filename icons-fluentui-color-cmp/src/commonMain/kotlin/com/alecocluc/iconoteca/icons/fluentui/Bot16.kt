package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Bot16: ImageVector
    get() {
        if (_Bot16 != null) {
            return _Bot16!!
        }
        _Bot16 = ImageVector.Builder(
            name = "Bot16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(0.6933f, 7.8074f), radius = 14.2768f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 9.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.35f)
                curveToRelative(0f, 1.3f, 0.6f, 2.25f, 1.55f, 2.84f)
                curveToRelative(0.93f, 0.58f, 2.16f, 0.81f, 3.45f, 0.81f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 3.45f, -0.8f)
                arcTo(3.18f, 3.18f, 0f, false, false, 13f, 11.34f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(8f, 8.85f), end = Offset(10.7f, 18.01f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 9.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.35f)
                curveToRelative(0f, 1.3f, 0.6f, 2.25f, 1.55f, 2.84f)
                curveToRelative(0.93f, 0.58f, 2.16f, 0.81f, 3.45f, 0.81f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 3.45f, -0.8f)
                arcTo(3.18f, 3.18f, 0f, false, false, 13f, 11.34f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF8B52F4), 1f to Color(0xFF3D35B1), start = Offset(7.48f, 1f), end = Offset(8.53f, 2.23f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(2.2231f, -0.8271f), radius = 13.4772f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 6.5f)
                verticalLineToRelative(-3f)
                curveTo(4f, 2.67f, 4.67f, 2f, 5.5f, 2f)
                horizontalLineToRelative(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(9.11f, 4.31f), end = Offset(10.24f, 6.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFF9DCFA), start = Offset(6.11f, 4.31f), end = Offset(7.24f, 6.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.75f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
            }
        }.build()
        return _Bot16!!
    }

@Suppress("ObjectPropertyName")
private var _Bot16: ImageVector? = null
