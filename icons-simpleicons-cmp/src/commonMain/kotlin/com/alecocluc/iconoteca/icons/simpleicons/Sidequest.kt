package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Sidequest: ImageVector
    get() {
        if (_Sidequest != null) {
            return _Sidequest!!
        }
        _Sidequest = ImageVector.Builder(
            name = "Sidequest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 10.409f)
                lineTo(18.689f, 1.21f)
                horizontalLineTo(8.065f)
                lineToRelative(2.518f, 4.359f)
                lineToRelative(0.769f, 1.331f)
                lineToRelative(-0.918f, 1.592f)
                horizontalLineTo(8.598f)
                lineToRelative(-0.769f, -1.333f)
                lineToRelative(-2.517f, -4.36f)
                lineTo(0f, 11.999f)
                lineToRelative(5.311f, 9.199f)
                lineToRelative(2.518f, -4.36f)
                lineToRelative(0.769f, -1.333f)
                horizontalLineToRelative(1.836f)
                lineToRelative(0.919f, 1.593f)
                lineToRelative(-0.77f, 1.332f)
                lineToRelative(-2.517f, 4.359f)
                horizontalLineTo(18.69f)
                lineTo(24f, 13.59f)
                horizontalLineToRelative(-6.571f)
                lineToRelative(-0.919f, -1.591f)
                lineToRelative(0.919f, -1.59f)
                horizontalLineTo(24f)
                close()
                moveTo(5.288f, 5.328f)
                lineTo(6.27f, 7.03f)
                lineTo(4.763f, 9.64f)
                horizontalLineToRelative(6.334f)
                lineToRelative(3.169f, -5.486f)
                horizontalLineToRelative(-3.015f)
                lineToRelative(-0.983f, -1.702f)
                horizontalLineToRelative(7.046f)
                lineToRelative(-5.183f, 8.977f)
                horizontalLineTo(1.763f)
                lineToRelative(3.525f, -6.101f)
                close()
                moveToRelative(4.98f, 16.219f)
                lineToRelative(0.983f, -1.703f)
                horizontalLineToRelative(3.015f)
                lineToRelative(-3.169f, -5.488f)
                horizontalLineTo(4.763f)
                lineToRelative(1.507f, 2.611f)
                lineToRelative(-0.982f, 1.704f)
                lineToRelative(-3.525f, -6.104f)
                horizontalLineToRelative(10.368f)
                lineToRelative(1.364f, 2.363f)
                lineToRelative(3.819f, 6.617f)
                horizontalLineToRelative(-7.046f)
                close()
                moveToRelative(8.084f, -4.062f)
                lineToRelative(1.505f, -2.61f)
                horizontalLineToRelative(1.969f)
                lineToRelative(-3.525f, 6.102f)
                lineToRelative(-3.109f, -5.382f)
                lineToRelative(-2.077f, -3.596f)
                lineToRelative(2.459f, -4.257f)
                lineToRelative(2.727f, -4.72f)
                lineToRelative(3.525f, 6.102f)
                horizontalLineToRelative(-1.969f)
                lineToRelative(-1.505f, -2.611f)
                lineToRelative(-3.17f, 5.486f)
                lineToRelative(3.17f, 5.486f)
                close()
            }
        }.build()
        return _Sidequest!!
    }

@Suppress("ObjectPropertyName")
private var _Sidequest: ImageVector? = null
