package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HouseSiding: ImageVector
    get() {
        if (_HouseSiding != null) {
            return _HouseSiding!!
        }
        _HouseSiding = ImageVector.Builder(
            name = "HouseSiding",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.46f, 0f, 0.68f, -0.57f, 0.33f, -0.87f)
                lineTo(12.67f, 3.6f)
                curveToRelative(-0.38f, -0.34f, -0.96f, -0.34f, -1.34f, 0f)
                lineToRelative(-8.36f, 7.53f)
                curveToRelative(-0.34f, 0.3f, -0.13f, 0.87f, 0.33f, 0.87f)
                horizontalLineTo(5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-7f)
                close()
                moveTo(7.21f, 10f)
                horizontalLineToRelative(9.58f)
                lineToRelative(0.21f, 0.19f)
                verticalLineTo(12f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1.81f)
                lineToRelative(0.21f, -0.19f)
                close()
                moveToRelative(7.36f, -2f)
                horizontalLineTo(9.43f)
                lineTo(12f, 5.69f)
                lineTo(14.57f, 8f)
                close()
                moveTo(7f, 16f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _HouseSiding!!
    }

@Suppress("ObjectPropertyName")
private var _HouseSiding: ImageVector? = null
