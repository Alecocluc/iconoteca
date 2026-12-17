package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._2kPlus: ImageVector
    get() {
        if (__2kPlus != null) {
            return __2kPlus!!
        }
        __2kPlus = ImageVector.Builder(
            name = "_2kPlus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveToRelative(-11f, 9.5f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(10f)
                verticalLineTo(15f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(2.5f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(4.25f, 2.5f)
                lineToRelative(-1.75f, -2.25f)
                verticalLineTo(15f)
                horizontalLineTo(11f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.25f)
                lineTo(14.25f, 9f)
                horizontalLineTo(16f)
                lineToRelative(-2.25f, 3f)
                lineTo(16f, 15f)
                horizontalLineToRelative(-1.75f)
                close()
                moveTo(19f, 12.5f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return __2kPlus!!
    }

@Suppress("ObjectPropertyName")
private var __2kPlus: ImageVector? = null
