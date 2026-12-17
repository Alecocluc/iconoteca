package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RollerShades: ImageVector
    get() {
        if (_RollerShades != null) {
            return _RollerShades!!
        }
        _RollerShades = ImageVector.Builder(
            name = "RollerShades",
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
                moveTo(6f, 19f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(1.8f)
                curveToRelative(-0.4f, 0.3f, -0.8f, 0.8f, -0.8f, 1.4f)
                curveToRelative(0f, 1f, 0.8f, 1.8f, 1.8f, 1.8f)
                reflectiveCurveToRelative(1.8f, -0.8f, 1.8f, -1.8f)
                curveToRelative(0f, -0.6f, -0.3f, -1.1f, -0.8f, -1.4f)
                verticalLineTo(13f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _RollerShades!!
    }

@Suppress("ObjectPropertyName")
private var _RollerShades: ImageVector? = null
