package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ReduceCapacity: ImageVector
    get() {
        if (_ReduceCapacity != null) {
            return _ReduceCapacity!!
        }
        _ReduceCapacity = ImageVector.Builder(
            name = "ReduceCapacity",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(4.78f, 3.58f)
                arcTo(6.95f, 6.95f, 0f, false, false, 18f, 7f)
                curveToRelative(-0.67f, 0f, -1.31f, 0.1f, -1.92f, 0.28f)
                curveToRelative(0.58f, 0.55f, 0.92f, 1.32f, 0.92f, 2.15f)
                verticalLineTo(10f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                close()
                moveTo(6f, 6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(1.92f, 1.28f)
                curveTo(7.31f, 7.1f, 6.67f, 7f, 6f, 7f)
                curveToRelative(-0.99f, 0f, -1.93f, 0.21f, -2.78f, 0.58f)
                arcTo(2.01f, 2.01f, 0f, false, false, 2f, 9.43f)
                verticalLineTo(10f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.83f, 0.34f, -1.6f, 0.92f, -2.15f)
                close()
                moveTo(10f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(6f, 6f)
                horizontalLineTo(8f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, 0.48f, -1.53f, 1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, 5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, true, 16f, 9.43f)
                verticalLineTo(10f)
                close()
                moveToRelative(-1f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(6f, 6f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, 0.48f, -1.53f, 1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, 5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, true, 21f, 21.43f)
                verticalLineTo(22f)
                close()
                moveTo(5f, 16f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(6f, 6f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.57f)
                curveToRelative(0f, -0.81f, 0.48f, -1.53f, 1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, true, 5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, true, 11f, 21.43f)
                verticalLineTo(22f)
                close()
                moveToRelative(1.75f, -9f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
                horizontalLineToRelative(-2.25f)
                close()
            }
        }.build()
        return _ReduceCapacity!!
    }

@Suppress("ObjectPropertyName")
private var _ReduceCapacity: ImageVector? = null
