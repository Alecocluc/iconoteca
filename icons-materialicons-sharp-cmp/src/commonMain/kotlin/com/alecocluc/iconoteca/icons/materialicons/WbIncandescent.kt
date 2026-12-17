package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WbIncandescent: ImageVector
    get() {
        if (_WbIncandescent != null) {
            return _WbIncandescent!!
        }
        _WbIncandescent = ImageVector.Builder(
            name = "WbIncandescent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.55f, 19.09f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.79f, -1.8f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-1.79f, 1.8f)
                close()
                moveTo(11f, 23f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.95f)
                horizontalLineToRelative(-2f)
                verticalLineTo(23f)
                close()
                moveTo(4f, 11.05f)
                horizontalLineTo(1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(11f, -4.19f)
                verticalLineTo(2.05f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.81f)
                curveTo(7.21f, 7.9f, 6f, 9.83f, 6f, 12.05f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                reflectiveCurveToRelative(6f, -2.69f, 6f, -6f)
                curveToRelative(0f, -2.22f, -1.21f, -4.15f, -3f, -5.19f)
                close()
                moveToRelative(5f, 4.19f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-2.76f, 7.66f)
                lineToRelative(1.79f, 1.8f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.8f, -1.79f)
                lineToRelative(-1.4f, 1.4f)
                close()
            }
        }.build()
        return _WbIncandescent!!
    }

@Suppress("ObjectPropertyName")
private var _WbIncandescent: ImageVector? = null
