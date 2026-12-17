package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Lightbulb24: ImageVector
    get() {
        if (_Lightbulb24 != null) {
            return _Lightbulb24!!
        }
        _Lightbulb24 = ImageVector.Builder(
            name = "Lightbulb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(7.42f, 7.57f), radius = 14.468f, tileMode = TileMode.Clamp),
            ) {
                moveTo(15.25f, 20.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.02f, 1.73f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineToRelative(-2.12f)
                curveToRelative(-0.99f, 0f, -1.85f, -0.64f, -2.14f, -1.58f)
                lineToRelative(-0.05f, -0.16f)
                lineToRelative(-0.4f, -1.76f)
                horizontalLineToRelative(7.3f)
                lineToRelative(-0.4f, 1.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD34719), 1f to Color(0x00D34719), start = Offset(12f, 18.5f), end = Offset(12f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.25f, 20.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.02f, 1.73f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineToRelative(-2.12f)
                curveToRelative(-0.99f, 0f, -1.85f, -0.64f, -2.14f, -1.58f)
                lineToRelative(-0.05f, -0.16f)
                lineToRelative(-0.4f, -1.76f)
                horizontalLineToRelative(7.3f)
                lineToRelative(-0.4f, 1.76f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFE06B), 0.38f to Color(0xFFFFA43D), 1f to Color(0xFFE67505), center = Offset(7.1661f, 4.0139f), radius = 18.226f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.23f, 18f)
                horizontalLineToRelative(7.54f)
                lineToRelative(0.64f, -2.78f)
                curveToRelative(0.01f, -0.05f, 0.04f, -0.1f, 0.07f, -0.13f)
                curveToRelative(1.83f, -1.75f, 2.77f, -3.7f, 2.77f, -5.84f)
                arcToRelative(7.25f, 7.25f, 0f, true, false, -14.5f, 0f)
                curveToRelative(0f, 2.14f, 0.94f, 4.1f, 2.77f, 5.84f)
                curveToRelative(0.03f, 0.04f, 0.06f, 0.08f, 0.07f, 0.13f)
                lineTo(8.23f, 18f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFC7A3), 1f to Color(0xFFFF9C70), start = Offset(11.38f, 18.1f), end = Offset(12.73f, 20.87f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(8.46f, 19f)
                lineToRelative(-0.35f, -1.5f)
                horizontalLineToRelative(7.78f)
                lineToRelative(-0.35f, 1.5f)
                horizontalLineTo(8.46f)
                close()
            }
        }.build()
        return _Lightbulb24!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb24: ImageVector? = null
