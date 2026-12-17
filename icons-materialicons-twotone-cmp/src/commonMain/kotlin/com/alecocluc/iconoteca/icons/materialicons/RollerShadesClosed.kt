package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RollerShadesClosed: ImageVector
    get() {
        if (_RollerShadesClosed != null) {
            return _RollerShadesClosed!!
        }
        _RollerShadesClosed = ImageVector.Builder(
            name = "RollerShadesClosed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(10f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 19f)
                verticalLineTo(3f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                reflectiveCurveToRelative(1.75f, -0.78f, 1.75f, -1.75f)
                horizontalLineTo(22f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-9f, 0f)
                horizontalLineTo(6f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(6f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(10f)
                close()
            }
        }.build()
        return _RollerShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _RollerShadesClosed: ImageVector? = null
