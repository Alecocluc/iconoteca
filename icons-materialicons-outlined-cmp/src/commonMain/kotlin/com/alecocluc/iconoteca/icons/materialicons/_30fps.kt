package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined._30fps: ImageVector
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
                horizontalLineToRelative(6f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                verticalLineToRelative(-1.9f)
                arcTo(2.1f, 2.1f, 0f, false, false, 8.9f, 12f)
                arcTo(2.1f, 2.1f, 0f, false, false, 11f, 9.9f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                horizontalLineTo(2f)
                close()
                moveToRelative(17f, 3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-4f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                moveToRelative(0f, -3f)
                horizontalLineToRelative(-4f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(4f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                close()
            }
        }.build()
        return __30fps!!
    }

@Suppress("ObjectPropertyName")
private var __30fps: ImageVector? = null
