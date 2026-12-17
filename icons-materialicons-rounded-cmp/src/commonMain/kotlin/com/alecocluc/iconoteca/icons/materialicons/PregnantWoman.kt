package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PregnantWoman: ImageVector
    get() {
        if (_PregnantWoman != null) {
            return _PregnantWoman!!
        }
        _PregnantWoman = ImageVector.Builder(
            name = "PregnantWoman",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4f)
                curveToRelative(0f, -1.11f, 0.89f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.89f, 2f, 2f)
                reflectiveCurveToRelative(-0.89f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.89f, -2f, -2f)
                close()
                moveToRelative(7f, 9f)
                arcToRelative(3.285f, 3.285f, 0f, false, false, -2f, -3f)
                curveToRelative(0f, -1.71f, -1.42f, -3.08f, -3.16f, -3f)
                curveTo(9.22f, 7.09f, 8f, 8.54f, 8f, 10.16f)
                verticalLineTo(16f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                reflectiveCurveToRelative(1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _PregnantWoman!!
    }

@Suppress("ObjectPropertyName")
private var _PregnantWoman: ImageVector? = null
