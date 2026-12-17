package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PhoneLaptop20: ImageVector
    get() {
        if (_PhoneLaptop20 != null) {
            return _PhoneLaptop20!!
        }
        _PhoneLaptop20 = ImageVector.Builder(
            name = "PhoneLaptop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF63686E), 1f to Color(0xFF889096), start = Offset(18f, 14.86f), end = Offset(17.54f, 11.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.76f, 13f)
                horizontalLineTo(4.24f)
                arcToRelative(1f, 1f, 0f, false, false, -0.45f, 0.1f)
                lineToRelative(-1.34f, 0.68f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.45f, 0.72f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.45f, -0.72f)
                lineToRelative(-1.34f, -0.67f)
                arcToRelative(1f, 1f, 0f, false, false, -0.45f, -0.11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF889096), 1f to Color(0xFFAAB3BD), start = Offset(18f, 14.93f), end = Offset(17.88f, 13.08f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.5f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 1f to Color(0xFF4894FE), start = Offset(12.8f, 4f), end = Offset(13.28f, 14.3f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 4f)
                curveTo(3.67f, 4f, 3f, 4.67f, 3f, 5.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.56f to Color(0xFF4A43CB), 1f to Color(0x004A43CB), center = Offset(6f, 12f), radius = 4.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 5.5f)
                curveTo(3f, 4.67f, 3.67f, 4f, 4.5f, 4f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(0.26f)
                arcToRelative(1f, 1f, 0f, false, true, 0.45f, 0.1f)
                lineToRelative(1.34f, 0.68f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.45f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                curveToRelative(0f, -0.3f, 0.17f, -0.59f, 0.45f, -0.72f)
                lineToRelative(1.34f, -0.67f)
                arcToRelative(1f, 1f, 0f, false, true, 0.45f, -0.11f)
                horizontalLineToRelative(0.26f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFF08AF4), 0.54f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(0.2494f, 3.2229f), radius = 18.0277f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 8.5f)
                curveTo(2f, 7.67f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineToRelative(4f)
                curveTo(8.33f, 7f, 9f, 7.67f, 9f, 8.5f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 16.5f)
                verticalLineToRelative(-8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD6CFFF), center = Offset(4.1849f, 15.0647f), radius = 3.0342f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _PhoneLaptop20!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneLaptop20: ImageVector? = null
