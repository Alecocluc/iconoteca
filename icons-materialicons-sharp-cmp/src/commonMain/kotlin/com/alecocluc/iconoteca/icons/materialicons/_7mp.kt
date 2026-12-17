package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._7mp: ImageVector
    get() {
        if (__7mp != null) {
            return __7mp!!
        }
        __7mp = ImageVector.Builder(
            name = "_7mp",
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
                moveToRelative(-1.25f, -7f)
                lineTo(12.62f, 7f)
                horizontalLineTo(10f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(4.87f)
                lineToRelative(-1.87f, 6f)
                horizontalLineToRelative(-1.75f)
                close()
                moveTo(18f, 17f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(18f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return __7mp!!
    }

@Suppress("ObjectPropertyName")
private var __7mp: ImageVector? = null
