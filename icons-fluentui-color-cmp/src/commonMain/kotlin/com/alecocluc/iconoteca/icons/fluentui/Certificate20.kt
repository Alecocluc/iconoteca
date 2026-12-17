package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Certificate20: ImageVector
    get() {
        if (_Certificate20 != null) {
            return _Certificate20!!
        }
        _Certificate20 = ImageVector.Builder(
            name = "Certificate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF2764E7), start = Offset(2.57f, 5.25f), end = Offset(10.44f, 16.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -0.5f, -0.06f)
                verticalLineToRelative(-1.2f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, -2.24f)
                horizontalLineTo(2f)
                verticalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(19.5f, 17.5f), end = Offset(14.03f, 1.01f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(5f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(5.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(5.5f, 13f), radius = 7.5f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 13.74f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, 5f, 0f)
                verticalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineToRelative(-1.4f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.6f, 0f)
                lineTo(3.8f, 18.4f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 18f)
                verticalLineToRelative(-4.26f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-13.124f, -16.4962f), radius = 39.0722f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 15f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
            }
        }.build()
        return _Certificate20!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate20: ImageVector? = null
