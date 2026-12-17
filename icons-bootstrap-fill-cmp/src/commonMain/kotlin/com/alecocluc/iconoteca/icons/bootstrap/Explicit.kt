package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.Explicit: ImageVector
    get() {
        if (_Explicit != null) {
            return _Explicit!!
        }
        _Explicit = ImageVector.Builder(
            name = "Explicit",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 0f)
                arcTo(2.5f, 2.5f, 0f, false, false, 0f, 2.5f)
                verticalLineToRelative(11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2.5f, 16f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 0f)
                close()
                moveToRelative(4.326f, 10.88f)
                horizontalLineTo(10.5f)
                verticalLineTo(12f)
                horizontalLineToRelative(-5f)
                verticalLineTo(4.002f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.12f)
                horizontalLineTo(6.826f)
                verticalLineTo(7.4f)
                horizontalLineToRelative(3.457f)
                verticalLineToRelative(1.073f)
                horizontalLineTo(6.826f)
                close()
            }
        }.build()
        return _Explicit!!
    }

@Suppress("ObjectPropertyName")
private var _Explicit: ImageVector? = null
