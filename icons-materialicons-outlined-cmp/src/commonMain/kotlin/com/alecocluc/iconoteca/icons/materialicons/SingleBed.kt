package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SingleBed: ImageVector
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
                moveTo(20f, 12f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1.33f)
                lineTo(6f, 19f)
                horizontalLineToRelative(1f)
                lineToRelative(0.67f, -2f)
                horizontalLineToRelative(8.67f)
                lineToRelative(0.66f, 2f)
                horizontalLineToRelative(1f)
                lineToRelative(0.67f, -2f)
                horizontalLineTo(20f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-4f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                close()
                moveTo(8f, 7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(3f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                close()
                moveToRelative(-2f, 5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(3f)
                horizontalLineTo(6f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _SingleBed!!
    }

@Suppress("ObjectPropertyName")
private var _SingleBed: ImageVector? = null
