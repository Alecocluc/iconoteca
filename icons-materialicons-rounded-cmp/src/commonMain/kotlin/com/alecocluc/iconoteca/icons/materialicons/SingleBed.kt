package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SingleBed: ImageVector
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
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(1.33f)
                lineToRelative(0.51f, 1.53f)
                curveToRelative(0.1f, 0.28f, 0.36f, 0.47f, 0.66f, 0.47f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0.66f, -0.47f)
                lineTo(7.67f, 17f)
                horizontalLineToRelative(8.67f)
                lineToRelative(0.51f, 1.53f)
                curveToRelative(0.09f, 0.28f, 0.35f, 0.47f, 0.65f, 0.47f)
                arcToRelative(0.7f, 0.7f, 0f, false, false, 0.66f, -0.47f)
                lineToRelative(0.51f, -1.53f)
                horizontalLineTo(20f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-7f, 0f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(5f, 0f)
                horizontalLineToRelative(-3f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _SingleBed!!
    }

@Suppress("ObjectPropertyName")
private var _SingleBed: ImageVector? = null
