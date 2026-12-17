package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ViewInAr: ImageVector
    get() {
        if (_ViewInAr != null) {
            return _ViewInAr!!
        }
        _ViewInAr = ImageVector.Builder(
            name = "ViewInAr",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                close()
                moveToRelative(3f, 20f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(3f, 3f)
                horizontalLineToRelative(3f)
                verticalLineTo(1f)
                horizontalLineTo(1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(0f, 15f)
                horizontalLineTo(1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                close()
                moveTo(19f, 7.97f)
                lineToRelative(-7f, -4.03f)
                lineToRelative(-7f, 4.03f)
                verticalLineToRelative(8.06f)
                lineToRelative(7f, 4.03f)
                lineToRelative(7f, -4.03f)
                verticalLineTo(7.97f)
                close()
                moveToRelative(-8f, 9.2f)
                lineToRelative(-4f, -2.3f)
                verticalLineToRelative(-4.63f)
                lineToRelative(4f, 2.33f)
                verticalLineToRelative(4.6f)
                close()
                moveToRelative(1f, -6.33f)
                lineTo(8.04f, 8.53f)
                lineTo(12f, 6.25f)
                lineToRelative(3.96f, 2.28f)
                lineTo(12f, 10.84f)
                close()
                moveToRelative(5f, 4.03f)
                lineToRelative(-4f, 2.3f)
                verticalLineToRelative(-4.6f)
                lineToRelative(4f, -2.33f)
                verticalLineToRelative(4.63f)
                close()
            }
        }.build()
        return _ViewInAr!!
    }

@Suppress("ObjectPropertyName")
private var _ViewInAr: ImageVector? = null
