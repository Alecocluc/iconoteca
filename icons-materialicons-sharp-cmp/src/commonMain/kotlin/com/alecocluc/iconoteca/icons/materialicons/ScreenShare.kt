package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ScreenShare: ImageVector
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
            ) {
                moveToRelative(20f, 18f)
                lineToRelative(2f, -2f)
                verticalLineTo(4f)
                horizontalLineTo(2f)
                verticalLineToRelative(12f)
                lineToRelative(2f, 2f)
                horizontalLineTo(0f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-7f, -3.53f)
                verticalLineToRelative(-2.19f)
                curveToRelative(-2.78f, 0f, -4.61f, 0.85f, -6f, 2.72f)
                curveToRelative(0.56f, -2.67f, 2.11f, -5.33f, 6f, -5.87f)
                verticalLineTo(7f)
                lineToRelative(4f, 3.73f)
                lineToRelative(-4f, 3.74f)
                close()
            }
        }.build()
        return _ScreenShare!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenShare: ImageVector? = null
