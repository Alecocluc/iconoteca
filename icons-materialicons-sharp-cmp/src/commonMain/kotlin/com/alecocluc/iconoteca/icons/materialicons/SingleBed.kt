package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SingleBed: ImageVector
    get() {
        if (_SingleBed != null) {
            return _SingleBed!!
        }
        _SingleBed = ImageVector.Builder(
            name = "SingleBed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(5f)
                horizontalLineTo(4f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(1.33f)
                lineTo(6f, 19f)
                horizontalLineToRelative(1f)
                lineToRelative(0.67f, -2f)
                horizontalLineToRelative(8.67f)
                lineToRelative(0.66f, 2f)
                horizontalLineToRelative(1f)
                lineToRelative(0.67f, -2f)
                horizontalLineTo(20f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-7f, 0f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _SingleBed!!
    }

@Suppress("ObjectPropertyName")
private var _SingleBed: ImageVector? = null
