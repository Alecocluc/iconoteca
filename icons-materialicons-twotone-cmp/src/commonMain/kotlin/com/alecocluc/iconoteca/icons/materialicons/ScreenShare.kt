package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ScreenShare: ImageVector
    get() {
        if (_ScreenShare != null) {
            return _ScreenShare!!
        }
        _ScreenShare = ImageVector.Builder(
            name = "ScreenShare",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(20f, 16f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(10.01f)
                lineTo(20f, 16f)
                close()
                moveToRelative(-7f, -1.53f)
                verticalLineToRelative(-2.19f)
                curveToRelative(-2.78f, 0f, -4.61f, 0.85f, -6f, 2.72f)
                curveToRelative(0.56f, -2.67f, 2.11f, -5.33f, 6f, -5.87f)
                verticalLineTo(7f)
                lineToRelative(4f, 3.73f)
                lineToRelative(-4f, 3.74f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 18f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(22f, 6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(4f, 16f)
                verticalLineTo(6f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(10.01f)
                lineTo(4f, 16f)
                close()
                moveToRelative(9f, -6.87f)
                curveToRelative(-3.89f, 0.54f, -5.44f, 3.2f, -6f, 5.87f)
                curveToRelative(1.39f, -1.87f, 3.22f, -2.72f, 6f, -2.72f)
                verticalLineToRelative(2.19f)
                lineToRelative(4f, -3.74f)
                lineTo(13f, 7f)
                verticalLineToRelative(2.13f)
                close()
            }
        }.build()
        return _ScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenShare: ImageVector? = null
