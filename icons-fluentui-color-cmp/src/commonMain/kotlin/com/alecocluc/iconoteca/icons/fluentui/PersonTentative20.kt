package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonTentative20: ImageVector
    get() {
        if (_PersonTentative20 != null) {
            return _PersonTentative20!!
        }
        _PersonTentative20 = ImageVector.Builder(
            name = "PersonTentative20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(5.33f, 11.93f), end = Offset(7.59f, 19.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.67f, 11f)
                horizontalLineTo(4.01f)
                arcTo(2f, 2f, 0f, false, false, 2f, 13f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.84f, 0f, 1.64f, -0.08f, 2.4f, -0.24f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 0.27f, -6.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(9f, 10.17f), end = Offset(12.17f, 22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.67f, 11f)
                horizontalLineTo(4.01f)
                arcTo(2f, 2f, 0f, false, false, 2f, 13f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.84f, 0f, 1.64f, -0.08f, 2.4f, -0.24f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 0.27f, -6.76f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.42f to Color(0xFF30116E), 1f to Color(0x0030116E), center = Offset(15f, 15f), radius = 7.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(11.67f, 11f)
                horizontalLineTo(4.01f)
                arcTo(2f, 2f, 0f, false, false, 2f, 13f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.84f, 0f, 1.64f, -0.08f, 2.4f, -0.24f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, 0.27f, -6.76f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(6.9f, 3.06f), end = Offset(10.98f, 9.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF29C3FF), 1f to Color(0xFF0078D4), start = Offset(10f, 10.28f), end = Offset(19.75f, 19.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 10f)
                horizontalLineToRelative(0.28f)
                lineToRelative(-4.77f, 4.78f)
                lineToRelative(-0.01f, -0.28f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                close()
                moveToRelative(-3.52f, 7.3f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.74f, -1.34f)
                lineToRelative(5.61f, -5.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.12f)
                curveToRelative(0.5f, 0.17f, 0.95f, 0.42f, 1.36f, 0.74f)
                lineToRelative(-6.33f, 6.33f)
                close()
                moveToRelative(7.78f, -4.26f)
                curveToRelative(-0.17f, -0.5f, -0.43f, -0.95f, -0.74f, -1.35f)
                lineToRelative(-6.33f, 6.33f)
                curveToRelative(0.4f, 0.32f, 0.87f, 0.57f, 1.37f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, -0.11f)
                lineToRelative(5.6f, -5.61f)
                close()
                moveToRelative(-4.54f, 5.95f)
                lineToRelative(0.28f, 0.01f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.78f)
                lineToRelative(-4.78f, 4.77f)
                close()
            }
        }.build()
        return _PersonTentative20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonTentative20: ImageVector? = null
