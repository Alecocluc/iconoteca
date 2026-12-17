package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FoodBank: ImageVector
    get() {
        if (_FoodBank != null) {
            return _FoodBank!!
        }
        _FoodBank = ImageVector.Builder(
            name = "FoodBank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 5.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                moveToRelative(-0.5f, 4f)
                verticalLineToRelative(3f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(1.5f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                verticalLineTo(18f)
                horizontalLineToRelative(1f)
                verticalLineTo(9.5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 5.5f)
                lineToRelative(6f, 4.5f)
                verticalLineToRelative(9f)
                horizontalLineTo(6f)
                verticalLineToRelative(-9f)
                lineToRelative(6f, -4.5f)
                moveTo(12f, 3f)
                lineTo(4f, 9f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                lineToRelative(-8f, -6f)
                close()
                moveToRelative(-0.5f, 6.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-0.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-4f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(1.5f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                verticalLineTo(18f)
                horizontalLineToRelative(1f)
                verticalLineTo(9.5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                close()
            }
        }.build()
        return _FoodBank!!
    }

@Suppress("ObjectPropertyName")
private var _FoodBank: ImageVector? = null
