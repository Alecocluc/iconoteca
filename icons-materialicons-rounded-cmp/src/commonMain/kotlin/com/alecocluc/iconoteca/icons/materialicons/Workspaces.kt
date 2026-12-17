package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Workspaces: ImageVector
    get() {
        if (_Workspaces != null) {
            return _Workspaces!!
        }
        _Workspaces = ImageVector.Builder(
            name = "Workspaces",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 13f)
                curveToRelative(-2.2f, 0f, -4f, 1.8f, -4f, 4f)
                reflectiveCurveToRelative(1.8f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.8f, 4f, -4f)
                reflectiveCurveToRelative(-1.8f, -4f, -4f, -4f)
                close()
                moveToRelative(6f, -10f)
                curveTo(9.8f, 3f, 8f, 4.8f, 8f, 7f)
                reflectiveCurveToRelative(1.8f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.8f, 4f, -4f)
                reflectiveCurveToRelative(-1.8f, -4f, -4f, -4f)
                close()
                moveToRelative(6f, 10f)
                curveToRelative(-2.2f, 0f, -4f, 1.8f, -4f, 4f)
                reflectiveCurveToRelative(1.8f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.8f, 4f, -4f)
                reflectiveCurveToRelative(-1.8f, -4f, -4f, -4f)
                close()
            }
        }.build()
        return _Workspaces!!
    }

@Suppress("ObjectPropertyName")
private var _Workspaces: ImageVector? = null
