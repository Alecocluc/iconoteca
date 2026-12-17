package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._30fps: ImageVector
    get() {
        if (__30fps != null) {
            return __30fps!!
        }
        __30fps = ImageVector.Builder(
            name = "_30fps",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(5f)
                verticalLineTo(16f)
                horizontalLineTo(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(9f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                close()
                moveToRelative(17f, 3f)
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
            }
        }.build()
        return __30fps!!
    }

@Suppress("ObjectPropertyName")
private var __30fps: ImageVector? = null
