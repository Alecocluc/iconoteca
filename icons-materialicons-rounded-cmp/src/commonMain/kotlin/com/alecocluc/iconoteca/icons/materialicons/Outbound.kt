package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Outbound: ImageVector
    get() {
        if (_Outbound != null) {
            return _Outbound!!
        }
        _Outbound = ImageVector.Builder(
            name = "Outbound",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(1.88f, 9.54f)
                lineToRelative(-4.25f, 4.25f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, -1.41f)
                lineToRelative(4.25f, -4.25f)
                lineToRelative(-1.27f, -1.27f)
                arcToRelative(0.503f, 0.503f, 0f, false, true, 0.35f, -0.86f)
                horizontalLineToRelative(3.94f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3.94f)
                curveToRelative(0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f)
                lineToRelative(-1.26f, -1.25f)
                close()
            }
        }.build()
        return _Outbound!!
    }

@Suppress("ObjectPropertyName")
private var _Outbound: ImageVector? = null
