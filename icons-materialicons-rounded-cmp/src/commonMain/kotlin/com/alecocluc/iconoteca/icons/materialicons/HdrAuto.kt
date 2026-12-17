package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HdrAuto: ImageVector
    get() {
        if (_HdrAuto != null) {
            return _HdrAuto!!
        }
        _HdrAuto = ImageVector.Builder(
            name = "HdrAuto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.04f, 8.04f)
                horizontalLineToRelative(-0.09f)
                lineToRelative(-1.6f, 4.55f)
                horizontalLineToRelative(3.29f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(3f, 14.41f)
                lineToRelative(-0.78f, -2.22f)
                horizontalLineTo(9.78f)
                lineToRelative(-0.79f, 2.22f)
                curveToRelative(-0.12f, 0.35f, -0.46f, 0.59f, -0.83f, 0.59f)
                arcToRelative(0.887f, 0.887f, 0f, false, true, -0.83f, -1.2f)
                lineToRelative(3.34f, -8.88f)
                arcToRelative(1.42f, 1.42f, 0f, false, true, 2.66f, 0f)
                lineToRelative(3.34f, 8.88f)
                curveToRelative(0.22f, 0.58f, -0.21f, 1.2f, -0.83f, 1.2f)
                curveToRelative(-0.38f, 0f, -0.72f, -0.24f, -0.84f, -0.59f)
                close()
            }
        }.build()
        return _HdrAuto!!
    }

@Suppress("ObjectPropertyName")
private var _HdrAuto: ImageVector? = null
