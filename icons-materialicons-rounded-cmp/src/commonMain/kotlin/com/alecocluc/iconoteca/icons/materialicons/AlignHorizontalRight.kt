package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AlignHorizontalRight: ImageVector
    get() {
        if (_AlignHorizontalRight != null) {
            return _AlignHorizontalRight!!
        }
        _AlignHorizontalRight = ImageVector.Builder(
            name = "AlignHorizontalRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                close()
                moveTo(3.5f, 10f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveTo(17.33f, 7f, 16.5f, 7f)
                horizontalLineToRelative(-13f)
                curveTo(2.67f, 7f, 2f, 7.67f, 2f, 8.5f)
                reflectiveCurveTo(2.67f, 10f, 3.5f, 10f)
                close()
                moveToRelative(6f, 7f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                reflectiveCurveToRelative(-0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                reflectiveCurveTo(8.67f, 17f, 9.5f, 17f)
                close()
            }
        }.build()
        return _AlignHorizontalRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalRight: ImageVector? = null
