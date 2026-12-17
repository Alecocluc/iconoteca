package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MailMultiple20: ImageVector
    get() {
        if (_MailMultiple20 != null) {
            return _MailMultiple20!!
        }
        _MailMultiple20 = ImageVector.Builder(
            name = "MailMultiple20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF1B44B1)),
            ) {
                moveTo(4f, 7.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 17f)
                horizontalLineToRelative(7f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 7.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF367AF2)),
            ) {
                moveTo(2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(10.78f, 7.36f), end = Offset(14.97f, 14.72f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(7f, 6.5f), end = Offset(2.33f, 15.17f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x002764E7), 1f to Color(0xFF2764E7), start = Offset(12.39f, 10.25f), end = Offset(13.41f, 15.86f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), start = Offset(11.17f, 6.67f), end = Offset(12.47f, 16.22f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(2f, 5.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 15f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                horizontalLineTo(2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 0.46f to Color(0xFF29C3FF), 1f to Color(0xFF4894FE), start = Offset(6.16f, 0.82f), end = Offset(11.09f, 12.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(1f)
                lineToRelative(6.75f, 3.43f)
                lineToRelative(0.08f, 0.04f)
                curveToRelative(0.14f, 0.05f, 0.3f, 0.04f, 0.42f, -0.04f)
                lineTo(16f, 6.5f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _MailMultiple20!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple20: ImageVector? = null
