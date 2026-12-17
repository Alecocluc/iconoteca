package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.HouseSiding: ImageVector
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
                fillAlpha = 0.3f,
            ) {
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
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 12f)
                horizontalLineToRelative(3f)
                lineTo(12f, 3f)
                lineTo(2f, 12f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-8f)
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
