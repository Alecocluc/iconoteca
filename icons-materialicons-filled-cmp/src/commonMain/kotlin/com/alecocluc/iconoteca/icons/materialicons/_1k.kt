package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled._1k: ImageVector
    get() {
        if (__1k != null) {
            return __1k!!
        }
        __1k = ImageVector.Builder(
            name = "_1k",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-8.5f, 12f)
                horizontalLineTo(9f)
                verticalLineToRelative(-4.5f)
                horizontalLineTo(7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(7f, 0f)
                horizontalLineToRelative(-1.75f)
                lineTo(14f, 12.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9f)
                horizontalLineTo(14f)
                verticalLineToRelative(2.25f)
                lineTo(15.75f, 9f)
                horizontalLineToRelative(1.75f)
                lineToRelative(-2.25f, 3f)
                lineToRelative(2.25f, 3f)
                close()
            }
        }.build()
        return __1k!!
    }

@Suppress("ObjectPropertyName")
private var __1k: ImageVector? = null
