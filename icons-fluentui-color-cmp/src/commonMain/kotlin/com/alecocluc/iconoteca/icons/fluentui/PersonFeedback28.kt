package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonFeedback28: ImageVector
    get() {
        if (_PersonFeedback28 != null) {
            return _PersonFeedback28!!
        }
        _PersonFeedback28 = ImageVector.Builder(
            name = "PersonFeedback28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.57f, 19.06f), end = Offset(8.29f, 27.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.47f, 23.92f)
                curveTo(4.78f, 25.3f, 6.81f, 26f, 9.5f, 26f)
                curveToRelative(2.7f, 0f, 4.72f, -0.7f, 6.03f, -2.08f)
                arcTo(5.44f, 5.44f, 0f, false, false, 17f, 20.24f)
                verticalLineToRelative(-0.01f)
                curveTo(17f, 19f, 16f, 18f, 14.77f, 18f)
                horizontalLineTo(4.23f)
                arcTo(2.22f, 2.22f, 0f, false, false, 2f, 20.2f)
                curveToRelative(0f, 0.2f, -0.04f, 2.12f, 1.47f, 3.72f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(9.5f, 17.05f), end = Offset(13.33f, 30.45f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.47f, 23.92f)
                curveTo(4.78f, 25.3f, 6.81f, 26f, 9.5f, 26f)
                curveToRelative(2.7f, 0f, 4.72f, -0.7f, 6.03f, -2.08f)
                arcTo(5.44f, 5.44f, 0f, false, false, 17f, 20.24f)
                verticalLineToRelative(-0.01f)
                curveTo(17f, 19f, 16f, 18f, 14.77f, 18f)
                horizontalLineTo(4.23f)
                arcTo(2.22f, 2.22f, 0f, false, false, 2f, 20.2f)
                curveToRelative(0f, 0.2f, -0.04f, 2.12f, 1.47f, 3.72f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7.27f, 9.13f), end = Offset(11.6f, 16.05f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 16.5f)
                arcToRelative(4.26f, 4.26f, 0f, false, true, 0f, -8.5f)
                arcToRelative(4.26f, 4.26f, 0f, false, true, 0f, 8.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(11.2353f, -1.6922f), radius = 22.1933f, tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.25f, -1.25f)
                verticalLineToRelative(-1.76f)
                arcTo(2.76f, 2.76f, 0f, false, true, 14f, 8.25f)
                verticalLineToRelative(-3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16.75f, 2f)
                horizontalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 26f, 4.75f)
                verticalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 23.25f, 11f)
                horizontalLineToRelative(-2.62f)
                lineToRelative(-1.88f, 2.5f)
                curveToRelative(-0.24f, 0.32f, -0.61f, 0.5f, -1f, 0.5f)
                close()
            }
        }.build()
        return _PersonFeedback28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback28: ImageVector? = null
