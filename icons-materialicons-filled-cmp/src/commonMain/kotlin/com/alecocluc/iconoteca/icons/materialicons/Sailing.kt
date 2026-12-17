package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Sailing: ImageVector
    get() {
        if (_Sailing != null) {
            return _Sailing!!
        }
        _Sailing = ImageVector.Builder(
            name = "Sailing",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 13.5f)
                verticalLineTo(2f)
                lineTo(3f, 13.5f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(10f, 0f)
                curveTo(21f, 6.5f, 14.5f, 1f, 12.5f, 1f)
                curveToRelative(0f, 0f, 1f, 3f, 1f, 6.5f)
                reflectiveCurveToRelative(-1f, 6f, -1f, 6f)
                horizontalLineTo(21f)
                close()
                moveToRelative(1f, 1.5f)
                horizontalLineTo(2f)
                arcToRelative(6.233f, 6.233f, 0f, false, false, 2.33f, 3.73f)
                curveToRelative(0.65f, -0.27f, 1.22f, -0.72f, 1.67f, -1.23f)
                curveToRelative(0.73f, 0.84f, 1.8f, 1.5f, 3f, 1.5f)
                reflectiveCurveToRelative(2.27f, -0.66f, 3f, -1.5f)
                curveToRelative(0.73f, 0.84f, 1.8f, 1.5f, 3f, 1.5f)
                reflectiveCurveToRelative(2.26f, -0.66f, 3f, -1.5f)
                curveToRelative(0.45f, 0.51f, 1.02f, 0.96f, 1.67f, 1.23f)
                curveToRelative(1.17f, -0.89f, 2.02f, -2.2f, 2.33f, -3.73f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1f)
                curveToRelative(-1.04f, 0f, -2.08f, -0.35f, -3f, -1f)
                curveToRelative(-1.83f, 1.3f, -4.17f, 1.3f, -6f, 0f)
                curveToRelative(-1.83f, 1.3f, -4.17f, 1.3f, -6f, 0f)
                curveToRelative(-0.91f, 0.65f, -1.96f, 1f, -3f, 1f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                curveToRelative(1.03f, 0f, 2.05f, -0.25f, 3f, -0.75f)
                curveToRelative(1.89f, 1f, 4.11f, 1f, 6f, 0f)
                curveToRelative(1.89f, 1f, 4.11f, 1f, 6f, 0f)
                curveToRelative(0.95f, 0.5f, 1.97f, 0.75f, 3f, 0.75f)
                horizontalLineToRelative(1f)
                close()
            }
        }.build()
        return _Sailing!!
    }

@Suppress("ObjectPropertyName")
private var _Sailing: ImageVector? = null
