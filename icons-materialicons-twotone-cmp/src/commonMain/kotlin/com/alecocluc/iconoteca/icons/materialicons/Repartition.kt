package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Repartition: ImageVector
    get() {
        if (_Repartition != null) {
            return _Repartition!!
        }
        _Repartition = ImageVector.Builder(
            name = "Repartition",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(15.67f, 17f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.33f)
                close()
                moveToRelative(-5.34f, 0f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.33f)
                close()
                moveTo(5f, 17f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 21f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-6f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(12.67f, -4f)
                horizontalLineTo(19f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.33f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-5.34f, 0f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3.33f)
                verticalLineToRelative(-2f)
                close()
                moveTo(5f, 17f)
                horizontalLineToRelative(3.33f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(1f, -7f)
                lineToRelative(1.42f, -1.42f)
                lineTo(5.83f, 7f)
                horizontalLineTo(17f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(14f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                horizontalLineTo(5.83f)
                lineToRelative(1.59f, -1.59f)
                lineTo(6f, 2f)
                lineTo(2f, 6f)
                lineToRelative(4f, 4f)
                close()
            }
        }.build()
        return _Repartition!!
    }

@Suppress("ObjectPropertyName")
private var _Repartition: ImageVector? = null
