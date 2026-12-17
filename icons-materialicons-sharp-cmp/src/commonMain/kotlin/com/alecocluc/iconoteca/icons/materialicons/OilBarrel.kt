package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.OilBarrel: ImageVector
    get() {
        if (_OilBarrel != null) {
            return _OilBarrel!!
        }
        _OilBarrel = ImageVector.Builder(
            name = "OilBarrel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-9f, 3f)
                curveToRelative(-1.66f, 0f, -3f, -1.32f, -3f, -2.95f)
                curveToRelative(0f, -1.3f, 0.52f, -1.67f, 3f, -4.55f)
                curveToRelative(2.47f, 2.86f, 3f, 3.24f, 3f, 4.55f)
                curveToRelative(0f, 1.63f, -1.34f, 2.95f, -3f, 2.95f)
                close()
            }
        }.build()
        return _OilBarrel!!
    }

@Suppress("ObjectPropertyName")
private var _OilBarrel: ImageVector? = null
