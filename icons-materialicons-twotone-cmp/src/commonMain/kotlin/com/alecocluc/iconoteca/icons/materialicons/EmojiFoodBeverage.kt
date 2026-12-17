package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EmojiFoodBeverage: ImageVector
    get() {
        if (_EmojiFoodBeverage != null) {
            return _EmojiFoodBeverage!!
        }
        _EmojiFoodBeverage = ImageVector.Builder(
            name = "EmojiFoodBeverage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(10f, 6.4f)
                lineToRelative(1.81f, 1.45f)
                curveToRelative(0.12f, 0.09f, 0.19f, 0.24f, 0.19f, 0.39f)
                verticalLineToRelative(4.26f)
                curveToRelative(0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.28f, 0f, -0.5f, -0.22f, -0.5f, -0.5f)
                verticalLineTo(8.24f)
                curveToRelative(0f, -0.15f, 0.07f, -0.3f, 0.19f, -0.39f)
                lineTo(9f, 6.4f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(1.4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 19f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                close()
                moveTo(20f, 3f)
                horizontalLineTo(4f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                horizontalLineToRelative(6f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(2f)
                curveToRelative(1.11f, 0f, 2f, -0.89f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                close()
                moveTo(9.5f, 7.28f)
                lineToRelative(1.5f, 1.2f)
                verticalLineTo(12f)
                horizontalLineTo(8f)
                verticalLineTo(8.48f)
                lineToRelative(1.5f, -1.2f)
                close()
                moveTo(16f, 13f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(8f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(1.4f)
                lineTo(7.19f, 7.85f)
                curveToRelative(-0.12f, 0.09f, -0.19f, 0.24f, -0.19f, 0.39f)
                verticalLineToRelative(4.26f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, -0.22f, 0.5f, -0.5f)
                verticalLineTo(8.24f)
                curveToRelative(0f, -0.15f, -0.07f, -0.3f, -0.19f, -0.39f)
                lineTo(10f, 6.4f)
                verticalLineTo(5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(4f, -5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _EmojiFoodBeverage!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiFoodBeverage: ImageVector? = null
