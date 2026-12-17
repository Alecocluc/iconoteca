package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CellTower: ImageVector
    get() {
        if (_CellTower != null) {
            return _CellTower!!
        }
        _CellTower = ImageVector.Builder(
            name = "CellTower",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(7.3f, 14.7f)
                lineToRelative(1.2f, -1.2f)
                curveToRelative(-1f, -1f, -1.5f, -2.3f, -1.5f, -3.5f)
                curveToRelative(0f, -1.3f, 0.5f, -2.6f, 1.5f, -3.5f)
                lineTo(7.3f, 5.3f)
                curveToRelative(-1.3f, 1.3f, -2f, 3f, -2f, 4.7f)
                reflectiveCurveToRelative(0.7f, 3.4f, 2f, 4.7f)
                close()
                moveTo(19.1f, 2.9f)
                lineToRelative(-1.2f, 1.2f)
                curveToRelative(1.6f, 1.6f, 2.4f, 3.8f, 2.4f, 5.9f)
                curveToRelative(0f, 2.1f, -0.8f, 4.3f, -2.4f, 5.9f)
                lineToRelative(1.2f, 1.2f)
                curveToRelative(2f, -2f, 2.9f, -4.5f, 2.9f, -7.1f)
                curveToRelative(0f, -2.6f, -1f, -5.1f, -2.9f, -7.1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.1f, 4.1f)
                lineTo(4.9f, 2.9f)
                curveTo(3f, 4.9f, 2f, 7.4f, 2f, 10f)
                curveToRelative(0f, 2.6f, 1f, 5.1f, 2.9f, 7.1f)
                lineToRelative(1.2f, -1.2f)
                curveToRelative(-1.6f, -1.6f, -2.4f, -3.8f, -2.4f, -5.9f)
                curveToRelative(0f, -2.1f, 0.8f, -4.3f, 2.4f, -5.9f)
                close()
                moveToRelative(10.6f, 10.6f)
                curveToRelative(1.3f, -1.3f, 2f, -3f, 2f, -4.7f)
                curveToRelative(-0.1f, -1.7f, -0.7f, -3.4f, -2f, -4.7f)
                lineToRelative(-1.2f, 1.2f)
                curveToRelative(1f, 1f, 1.5f, 2.3f, 1.5f, 3.5f)
                curveToRelative(0f, 1.3f, -0.5f, 2.6f, -1.5f, 3.5f)
                lineToRelative(1.2f, 1.2f)
                close()
                moveTo(14.5f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                curveToRelative(0f, 0.76f, 0.34f, 1.42f, 0.87f, 1.88f)
                lineTo(7f, 22f)
                horizontalLineToRelative(2f)
                lineToRelative(0.67f, -2f)
                horizontalLineToRelative(4.67f)
                lineToRelative(0.66f, 2f)
                horizontalLineToRelative(2f)
                lineToRelative(-3.37f, -10.12f)
                curveToRelative(0.53f, -0.46f, 0.87f, -1.12f, 0.87f, -1.88f)
                close()
                moveToRelative(-4.17f, 8f)
                lineTo(12f, 13f)
                lineToRelative(1.67f, 5f)
                horizontalLineToRelative(-3.34f)
                close()
            }
        }.build()
        return _CellTower!!
    }

@Suppress("ObjectPropertyName")
private var _CellTower: ImageVector? = null
