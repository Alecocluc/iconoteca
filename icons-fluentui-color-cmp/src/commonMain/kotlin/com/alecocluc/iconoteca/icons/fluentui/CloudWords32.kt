package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CloudWords32: ImageVector
    get() {
        if (_CloudWords32 != null) {
            return _CloudWords32!!
        }
        _CloudWords32 = ImageVector.Builder(
            name = "CloudWords32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(3f, 9.56f), end = Offset(15.02f, 27.96f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 19f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, true, false, -0.06f, -12f)
                arcToRelative(8f, 8f, 0f, false, false, -15.88f, 0f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(2f, 15.06f), end = Offset(10.09f, 22.22f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(14f, 19f)
                arcToRelative(6f, 6f, 0f, true, true, -12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(10.82f, 6.9f), end = Offset(12.94f, 17.93f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 22f)
                arcToRelative(8f, 8f, 0f, true, false, -7.94f, -9f)
                arcToRelative(6f, 6f, 0f, false, true, 5.36f, 8.58f)
                curveToRelative(0.81f, 0.27f, 1.68f, 0.42f, 2.58f, 0.42f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(8.69f, 19.1f), radius = 9.7542f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 22f)
                arcToRelative(8f, 8f, 0f, true, false, -7.94f, -9f)
                arcToRelative(6f, 6f, 0f, false, true, 5.36f, 8.58f)
                curveToRelative(0.81f, 0.27f, 1.68f, 0.42f, 2.58f, 0.42f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(14.83f, 4.81f), radius = 23.6561f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(2f, 19f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, true, false, -0.06f, -12f)
                arcToRelative(8f, 8f, 0f, false, false, -15.88f, 0f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFFFFFFF), start = Offset(32.67f, 25.33f), end = Offset(23.41f, 0.66f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(13f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(-7f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(13f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _CloudWords32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords32: ImageVector? = null
