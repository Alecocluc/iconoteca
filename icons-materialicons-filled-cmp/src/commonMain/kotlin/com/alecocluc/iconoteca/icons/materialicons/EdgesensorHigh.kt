package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.EdgesensorHigh: ImageVector
    get() {
        if (_EdgesensorHigh != null) {
            return _EdgesensorHigh!!
        }
        _EdgesensorHigh = ImageVector.Builder(
            name = "EdgesensorHigh",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineTo(3f)
                verticalLineTo(7f)
                close()
                moveToRelative(-3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineTo(0f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(22f, -3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineTo(7f)
                close()
                moveToRelative(-3f, 3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(-3f, -7.99f)
                lineTo(8f, 2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -1.99f, -2f, -1.99f)
                close()
                moveTo(16f, 17f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _EdgesensorHigh!!
    }

@Suppress("ObjectPropertyName")
private var _EdgesensorHigh: ImageVector? = null
