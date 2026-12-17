package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.EdgesensorLow: ImageVector
    get() {
        if (_EdgesensorLow != null) {
            return _EdgesensorLow!!
        }
        _EdgesensorLow = ImageVector.Builder(
            name = "EdgesensorLow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 15f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 10f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(2f, 7f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(7f)
                horizontalLineTo(2f)
                close()
                moveToRelative(14f, -4.99f)
                lineTo(8f, 2f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -1.99f, -2f, -1.99f)
                close()
                moveTo(16f, 20f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineTo(8f)
                verticalLineTo(7f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(0f, -12f)
                horizontalLineTo(8f)
                verticalLineTo(4f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _EdgesensorLow!!
    }

@Suppress("ObjectPropertyName")
private var _EdgesensorLow: ImageVector? = null
