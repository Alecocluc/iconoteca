package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp._10k: ImageVector
    get() {
        if (__10k != null) {
            return __10k!!
        }
        __10k = ImageVector.Builder(
            name = "_10k",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 10.5f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(10f)
                verticalLineToRelative(-3f)
                close()
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
                moveTo(7.5f, 15f)
                horizontalLineTo(6f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(4.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                close()
                moveTo(13f, 9f)
                verticalLineToRelative(6f)
                horizontalLineTo(8.5f)
                verticalLineTo(9f)
                horizontalLineTo(13f)
                close()
                moveToRelative(6f, 6f)
                horizontalLineToRelative(-1.75f)
                lineToRelative(-1.75f, -2.25f)
                verticalLineTo(15f)
                horizontalLineTo(14f)
                verticalLineTo(9f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(2.25f)
                lineTo(17.25f, 9f)
                horizontalLineTo(19f)
                lineToRelative(-2.25f, 3f)
                lineTo(19f, 15f)
                close()
            }
        }.build()
        return __10k!!
    }

@Suppress("ObjectPropertyName")
private var __10k: ImageVector? = null
