package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.ArrowDownLeftSquare: ImageVector
    get() {
        if (_ArrowDownLeftSquare != null) {
            return _ArrowDownLeftSquare!!
        }
        _ArrowDownLeftSquare = ImageVector.Builder(
            name = "ArrowDownLeftSquare",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                close()
                moveToRelative(8.096f, -10.803f)
                lineTo(6f, 9.293f)
                verticalLineTo(6.525f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineToRelative(3.975f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.707f)
                lineToRelative(4.096f, -4.096f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.707f, -0.707f)
            }
        }.build()
        return _ArrowDownLeftSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeftSquare: ImageVector? = null
