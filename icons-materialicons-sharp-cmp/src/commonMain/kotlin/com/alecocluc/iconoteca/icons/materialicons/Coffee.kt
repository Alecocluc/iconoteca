package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Coffee: ImageVector
    get() {
        if (_Coffee != null) {
            return _Coffee!!
        }
        _Coffee = ImageVector.Builder(
            name = "Coffee",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 3f)
                horizontalLineTo(4f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 3.87f, 3.13f, 7f, 7f, 7f)
                reflectiveCurveToRelative(7f, -3.13f, 7f, -7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(0.4f)
                curveToRelative(1.67f, 0f, 3.19f, -1.13f, 3.52f, -2.77f)
                arcTo(3.494f, 3.494f, 0f, false, false, 18.5f, 3f)
                close()
                moveTo(16f, 5f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(2.5f, 3f)
                horizontalLineTo(18f)
                verticalLineTo(5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveTo(19.33f, 8f, 18.5f, 8f)
                close()
                moveTo(4f, 19f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Coffee!!
    }

@Suppress("ObjectPropertyName")
private var _Coffee: ImageVector? = null
