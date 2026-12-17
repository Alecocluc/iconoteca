package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Curtains: ImageVector
    get() {
        if (_Curtains != null) {
            return _Curtains!!
        }
        _Curtains = ImageVector.Builder(
            name = "Curtains",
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
                moveTo(8.19f, 12f)
                curveToRelative(2.04f, -1.35f, 3.5f, -3.94f, 3.76f, -7f)
                horizontalLineToRelative(0.09f)
                curveToRelative(0.26f, 3.06f, 1.72f, 5.65f, 3.76f, 7f)
                curveToRelative(-2.04f, 1.35f, -3.5f, 3.94f, -3.76f, 7f)
                horizontalLineToRelative(-0.09f)
                curveToRelative(-0.26f, -3.06f, -1.72f, -5.65f, -3.76f, -7f)
                close()
            }
        }.build()
        return _Curtains!!
    }

@Suppress("ObjectPropertyName")
private var _Curtains: ImageVector? = null
