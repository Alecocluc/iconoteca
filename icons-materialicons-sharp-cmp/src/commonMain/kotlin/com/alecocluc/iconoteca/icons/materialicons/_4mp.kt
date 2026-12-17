package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._4mp: ImageVector
    get() {
        if (__4mp != null) {
            return __4mp!!
        }
        __4mp = ImageVector.Builder(
            name = "_4mp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 14f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(15f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                close()
                moveToRelative(9.5f, 15.5f)
                horizontalLineTo(11f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(4.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(-3f, -8.5f)
                verticalLineTo(5.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-3f)
                horizontalLineTo(14f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                verticalLineTo(10f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(8.5f, 7f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(18f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return __4mp!!
    }

@Suppress("ObjectPropertyName")
private var __4mp: ImageVector? = null
