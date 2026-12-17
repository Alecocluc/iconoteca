package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Living: ImageVector
    get() {
        if (_Living != null) {
            return _Living!!
        }
        _Living = ImageVector.Builder(
            name = "Living",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 12f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(-7f)
                verticalLineTo(12f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(11f)
                verticalLineTo(12f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 10f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-3f)
                lineToRelative(2.25f, -0.01f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-8.5f)
                verticalLineToRelative(2.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 2f)
                horizontalLineTo(2f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                verticalLineTo(2f)
                close()
                moveToRelative(-3f, 7.99f)
                verticalLineTo(18f)
                horizontalLineTo(5f)
                verticalLineToRelative(-8f)
                lineToRelative(1.25f, -0.01f)
                verticalLineTo(6f)
                horizontalLineToRelative(11.5f)
                verticalLineToRelative(3.99f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _Living!!
    }

@Suppress("ObjectPropertyName")
private var _Living: ImageVector? = null
