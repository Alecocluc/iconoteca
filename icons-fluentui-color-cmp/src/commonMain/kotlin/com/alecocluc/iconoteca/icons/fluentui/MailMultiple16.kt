package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.MailMultiple16: ImageVector
    get() {
        if (_MailMultiple16 != null) {
            return _MailMultiple16!!
        }
        _MailMultiple16 = ImageVector.Builder(
            name = "MailMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF1B44B1)),
            ) {
                moveTo(3f, 4f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF367AF2)),
            ) {
                moveTo(7.24f, 7.1f)
                lineTo(13f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(8.52f, 5.57f), end = Offset(12.03f, 11.81f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.24f, 7.1f)
                lineTo(13f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.23f to Color(0x000094F0), 0.43f to Color(0xFF0094F0), start = Offset(5.29f, 4.84f), end = Offset(1.39f, 12.2f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.24f, 7.1f)
                lineTo(13f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x002764E7), 1f to Color(0xFF2764E7), start = Offset(9.91f, 8f), end = Offset(10.75f, 12.73f), tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(7.24f, 7.1f)
                lineTo(13f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.53f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), start = Offset(8.86f, 4.98f), end = Offset(9.94f, 13.03f), tileMode = TileMode.Clamp),
                fillAlpha = 0.7f,
            ) {
                moveTo(7.24f, 7.1f)
                lineTo(13f, 4f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                lineToRelative(5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF6CE0FF), 0.46f to Color(0xFF29C3FF), 1f to Color(0xFF4894FE), start = Offset(4.56f, 0.08f), end = Offset(8.99f, 10.48f), tileMode = TileMode.Clamp),
            ) {
                moveTo(1f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(4.84f)
                lineToRelative(-5.76f, 3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, 0f)
                lineTo(1f, 4.84f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _MailMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _MailMultiple16: ImageVector? = null
