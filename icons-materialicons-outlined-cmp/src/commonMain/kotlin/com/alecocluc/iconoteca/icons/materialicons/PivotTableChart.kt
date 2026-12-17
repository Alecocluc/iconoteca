package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.PivotTableChart: ImageVector
    get() {
        if (_PivotTableChart != null) {
            return _PivotTableChart!!
        }
        _PivotTableChart = ImageVector.Builder(
            name = "PivotTableChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(11f)
                verticalLineTo(5f)
                close()
                moveTo(3f, 19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(9f)
                close()
                moveTo(3f, 5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                close()
                moveToRelative(15f, 3.99f)
                lineTo(14f, 13f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.59f, -1.6f)
                verticalLineTo(15f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineToRelative(-2.17f)
                lineToRelative(1.59f, -1.59f)
                lineTo(13f, 14f)
                lineToRelative(-4f, 4f)
                lineToRelative(4f, 4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(12.83f, 19f)
                horizontalLineTo(15f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                verticalLineToRelative(-2.18f)
                lineToRelative(1.59f, 1.6f)
                lineTo(22f, 13f)
                lineToRelative(-4f, -4.01f)
                close()
            }
        }.build()
        return _PivotTableChart!!
    }

@Suppress("ObjectPropertyName")
private var _PivotTableChart: ImageVector? = null
