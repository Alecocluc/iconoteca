package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._3gMobiledata: ImageVector
    get() {
        if (__3gMobiledata != null) {
            return __3gMobiledata!!
        }
        __3gMobiledata = ImageVector.Builder(
            name = "_3gMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                close()
                moveToRelative(18f, 4f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-9f)
                verticalLineTo(7f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return __3gMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var __3gMobiledata: ImageVector? = null
