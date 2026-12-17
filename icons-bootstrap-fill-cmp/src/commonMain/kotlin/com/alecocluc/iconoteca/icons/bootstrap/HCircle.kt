package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.HCircle: ImageVector
    get() {
        if (_HCircle != null) {
            return _HCircle!!
        }
        _HCircle = ImageVector.Builder(
            name = "HCircle",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                arcTo(8f, 8f, 0f, true, true, 0f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                moveToRelative(-5f, -3.998f)
                horizontalLineTo(9.67f)
                verticalLineToRelative(3.322f)
                horizontalLineTo(6.33f)
                verticalLineTo(4.002f)
                horizontalLineTo(5f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.33f)
                verticalLineTo(8.455f)
                horizontalLineToRelative(3.34f)
                verticalLineTo(12f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _HCircle!!
    }

@Suppress("ObjectPropertyName")
private var _HCircle: ImageVector? = null
