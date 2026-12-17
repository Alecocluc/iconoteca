package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VerticalShadesClosed: ImageVector
    get() {
        if (_VerticalShadesClosed != null) {
            return _VerticalShadesClosed!!
        }
        _VerticalShadesClosed = ImageVector.Builder(
            name = "VerticalShadesClosed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                horizontalLineTo(3f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(18f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(13f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(13f)
                verticalLineTo(5f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineTo(9.5f)
                verticalLineTo(5f)
                horizontalLineTo(11f)
                verticalLineToRelative(14f)
                close()
                moveTo(6f, 5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(14f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                close()
                moveToRelative(10.5f, 14f)
                verticalLineTo(5f)
                horizontalLineTo(18f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _VerticalShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalShadesClosed: ImageVector? = null
