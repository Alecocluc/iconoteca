package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.Tv: ImageVector
    get() {
        if (_Tv != null) {
            return _Tv!!
        }
        _Tv = ImageVector.Builder(
            name = "Tv",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 13.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 3f, 13f)
                horizontalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                moveTo(2f, 2f)
                horizontalLineToRelative(12f)
                reflectiveCurveToRelative(2f, 0f, 2f, 2f)
                verticalLineToRelative(6f)
                reflectiveCurveToRelative(0f, 2f, -2f, 2f)
                horizontalLineTo(2f)
                reflectiveCurveToRelative(-2f, 0f, -2f, -2f)
                verticalLineTo(4f)
                reflectiveCurveToRelative(0f, -2f, 2f, -2f)
            }
        }.build()
        return _Tv!!
    }

@Suppress("ObjectPropertyName")
private var _Tv: ImageVector? = null
