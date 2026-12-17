package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonFeedback48: ImageVector
    get() {
        if (_PersonFeedback48 != null) {
            return _PersonFeedback48!!
        }
        _PersonFeedback48 = ImageVector.Builder(
            name = "PersonFeedback48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9.18f, 31.86f), end = Offset(13.99f, 46.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 34.79f)
                curveToRelative(0f, 0.09f, 0.15f, 9.21f, 13f, 9.21f)
                reflectiveCurveToRelative(13f, -9.12f, 13f, -9.21f)
                verticalLineToRelative(-1.04f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 30f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 33.75f)
                verticalLineToRelative(1.04f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(16f, 28.33f), end = Offset(22.75f, 51.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 34.79f)
                curveToRelative(0f, 0.09f, 0.15f, 9.21f, 13f, 9.21f)
                reflectiveCurveToRelative(13f, -9.12f, 13f, -9.21f)
                verticalLineToRelative(-1.04f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 30f)
                horizontalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 33.75f)
                verticalLineToRelative(1.04f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(12.07f, 14.49f), end = Offset(19.71f, 26.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 27.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, -15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, 15f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(19.15f, -2.46f), radius = 38.8383f, tileMode = TileMode.Clamp),
            ) {
                moveTo(30.27f, 25f)
                curveToRelative(-0.24f, 0f, -0.49f, -0.04f, -0.73f, -0.12f)
                arcTo(2.21f, 2.21f, 0f, false, true, 28f, 22.75f)
                verticalLineToRelative(-2.81f)
                arcToRelative(4.76f, 4.76f, 0f, false, true, -4f, -4.69f)
                verticalLineToRelative(-6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 28.75f, 4f)
                horizontalLineToRelative(11.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 45f, 8.75f)
                verticalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 40.25f, 20f)
                horizontalLineToRelative(-5.12f)
                lineToRelative(-3.08f, 4.1f)
                curveToRelative(-0.44f, 0.58f, -1.09f, 0.9f, -1.78f, 0.9f)
                close()
            }
        }.build()
        return _PersonFeedback48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonFeedback48: ImageVector? = null
