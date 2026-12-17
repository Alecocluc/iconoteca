package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ReplayCircleFilled: ImageVector
    get() {
        if (_ReplayCircleFilled != null) {
            return _ReplayCircleFilled!!
        }
        _ReplayCircleFilled = ImageVector.Builder(
            name = "ReplayCircleFilled",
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
                moveToRelative(0f, 16.5f)
                curveToRelative(-3.31f, 0f, -6f, -2.69f, -6f, -6f)
                horizontalLineToRelative(2f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                curveToRelative(0f, -2.24f, -1.85f, -4.09f, -4.16f, -3.99f)
                lineToRelative(1.57f, 1.57f)
                lineTo(12f, 11.5f)
                lineToRelative(-4f, -4f)
                lineToRelative(4f, -4f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.6f, 1.6f)
                curveTo(15.28f, 6.4f, 18f, 9.18f, 18f, 12.5f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                close()
            }
        }.build()
        return _ReplayCircleFilled!!
    }

@Suppress("ObjectPropertyName")
private var _ReplayCircleFilled: ImageVector? = null
