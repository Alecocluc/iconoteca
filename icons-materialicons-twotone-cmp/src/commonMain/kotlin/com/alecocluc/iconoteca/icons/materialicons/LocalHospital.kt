package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocalHospital: ImageVector
    get() {
        if (_LocalHospital != null) {
            return _LocalHospital!!
        }
        _LocalHospital = ImageVector.Builder(
            name = "LocalHospital",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(5f, 19f)
                horizontalLineToRelative(14f)
                verticalLineTo(5f)
                horizontalLineTo(5f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(2f, -8.5f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(3f, 19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                close()
                moveToRelative(-2f, 14f)
                horizontalLineTo(5f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(14f)
                close()
                moveToRelative(-8.5f, -2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3.5f)
                close()
            }
        }.build()
        return _LocalHospital!!
    }

@Suppress("ObjectPropertyName")
private var _LocalHospital: ImageVector? = null
