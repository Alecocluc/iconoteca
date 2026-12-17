package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined._1xMobiledata: ImageVector
    get() {
        if (__1xMobiledata != null) {
            return __1xMobiledata!!
        }
        __1xMobiledata = ImageVector.Builder(
            name = "_1xMobiledata",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(10f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                horizontalLineTo(4f)
                verticalLineTo(7f)
                close()
                moveToRelative(11.83f, 4.72f)
                lineTo(18.66f, 7f)
                horizontalLineToRelative(-2.33f)
                lineToRelative(-1.66f, 2.77f)
                lineTo(13f, 7f)
                horizontalLineToRelative(-2.33f)
                lineToRelative(2.83f, 4.72f)
                lineTo(10.33f, 17f)
                horizontalLineToRelative(2.33f)
                lineToRelative(2f, -3.34f)
                lineToRelative(2f, 3.34f)
                horizontalLineTo(19f)
                lineToRelative(-3.17f, -5.28f)
                close()
            }
        }.build()
        return __1xMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var __1xMobiledata: ImageVector? = null
