package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._5g: ImageVector
    get() {
        if (__5g != null) {
            return __5g!!
        }
        __5g = ImageVector.Builder(
            name = "_5g",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 13f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-5f)
                verticalLineTo(9f)
                horizontalLineToRelative(7f)
                verticalLineTo(7f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(3f, 13f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-6f)
                horizontalLineTo(5f)
                verticalLineTo(9f)
                horizontalLineToRelative(5f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return __5g!!
    }

@Suppress("ObjectPropertyName")
private var __5g: ImageVector? = null
