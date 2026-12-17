package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Pattern: ImageVector
    get() {
        if (_Pattern != null) {
            return _Pattern!!
        }
        _Pattern = ImageVector.Builder(
            name = "Pattern",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(2f, 8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(6f, -6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(6f, 2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-0.02f, 6f)
                curveToRelative(-0.74f, 0f, -1.37f, 0.4f, -1.72f, 1f)
                horizontalLineToRelative(-2.54f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -3.44f, 0f)
                horizontalLineTo(8.41f)
                lineToRelative(3.07f, -3.07f)
                curveToRelative(0.17f, 0.04f, 0.34f, 0.07f, 0.52f, 0.07f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                curveToRelative(0f, -0.18f, -0.03f, -0.35f, -0.07f, -0.51f)
                lineToRelative(3.56f, -3.56f)
                curveToRelative(0.16f, 0.04f, 0.33f, 0.07f, 0.51f, 0.07f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                curveToRelative(0f, 0.18f, 0.03f, 0.35f, 0.07f, 0.51f)
                lineToRelative(-3.56f, 3.56f)
                curveToRelative(-0.16f, -0.04f, -0.33f, -0.07f, -0.51f, -0.07f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                curveToRelative(0f, 0.18f, 0.03f, 0.35f, 0.07f, 0.51f)
                lineToRelative(-3.56f, 3.56f)
                curveTo(6.35f, 16.03f, 6.18f, 16f, 6f, 16f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                curveToRelative(0.74f, 0f, 1.37f, -0.4f, 1.72f, -1f)
                horizontalLineToRelative(2.57f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, 3.44f, 0f)
                horizontalLineToRelative(2.55f)
                curveToRelative(0.34f, 0.6f, 0.98f, 1f, 1.72f, 1f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                curveToRelative(-0.02f, -1.1f, -0.92f, -2f, -2.02f, -2f)
                close()
            }
        }.build()
        return _Pattern!!
    }

@Suppress("ObjectPropertyName")
private var _Pattern: ImageVector? = null
