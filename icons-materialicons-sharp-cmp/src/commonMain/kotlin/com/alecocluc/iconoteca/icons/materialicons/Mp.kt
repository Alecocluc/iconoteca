package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.Mp: ImageVector
    get() {
        if (_Mp != null) {
            return _Mp!!
        }
        _Mp = ImageVector.Builder(
            name = "Mp",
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
                moveTo(6f, 9f)
                horizontalLineToRelative(6.5f)
                verticalLineToRelative(6f)
                horizontalLineTo(11f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-1f)
                verticalLineTo(15f)
                horizontalLineTo(6f)
                verticalLineTo(9f)
                close()
                moveToRelative(9f, 6f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(9f)
                horizontalLineTo(18f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(-3f)
                verticalLineTo(15f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(15f)
                verticalLineTo(12f)
                close()
            }
        }.build()
        return _Mp!!
    }

@Suppress("ObjectPropertyName")
private var _Mp: ImageVector? = null
