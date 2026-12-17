package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._4kPlus: ImageVector
    get() {
        if (__4kPlus != null) {
            return __4kPlus!!
        }
        __4kPlus = ImageVector.Builder(
            name = "_4kPlus",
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
                moveTo(11f, 13.5f)
                horizontalLineToRelative(-1f)
                verticalLineTo(15f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(9f)
                horizontalLineTo(7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(9f)
                horizontalLineTo(10f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(3.75f, 1.5f)
                lineTo(13f, 12.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9f)
                horizontalLineTo(13f)
                verticalLineToRelative(2.25f)
                lineTo(14.75f, 9f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-2.25f, 3f)
                lineToRelative(2.25f, 3f)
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
        return __4kPlus!!
    }

@Suppress("ObjectPropertyName")
private var __4kPlus: ImageVector? = null
