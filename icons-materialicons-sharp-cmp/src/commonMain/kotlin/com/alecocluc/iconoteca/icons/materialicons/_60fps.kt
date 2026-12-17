package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._60fps: ImageVector
    get() {
        if (__60fps != null) {
            return __60fps!!
        }
        __60fps = ImageVector.Builder(
            name = "_60fps",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 8f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-4f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                moveToRelative(3f, -3f)
                horizontalLineTo(12f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                close()
                moveTo(10f, 8f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-9f)
                horizontalLineTo(5f)
                verticalLineTo(8f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-2f, 5f)
                verticalLineToRelative(3f)
                horizontalLineTo(5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return __60fps!!
    }

@Suppress("ObjectPropertyName")
private var __60fps: ImageVector? = null
