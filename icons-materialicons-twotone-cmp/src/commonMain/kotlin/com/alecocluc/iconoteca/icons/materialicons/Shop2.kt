package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Shop2: ImageVector
    get() {
        if (_Shop2 != null) {
            return _Shop2!!
        }
        _Shop2 = ImageVector.Builder(
            name = "Shop2",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 16f)
                horizontalLineToRelative(14f)
                verticalLineTo(7f)
                horizontalLineTo(7f)
                verticalLineToRelative(9f)
                close()
                moveToRelative(5f, -8f)
                lineToRelative(5.5f, 3.5f)
                lineTo(12f, 15f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 9f)
                horizontalLineTo(1f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.11f, 0.89f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2f)
                horizontalLineTo(3f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.11f, -0.89f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                curveToRelative(-1.11f, 0f, -2f, 0.89f, -2f, 2f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.11f, 0.89f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.11f, 0f, 2f, -0.89f, 2f, -2f)
                verticalLineTo(5f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-6f, -2f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(3f)
                close()
                moveToRelative(9f, 13f)
                horizontalLineTo(7f)
                verticalLineTo(7f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                verticalLineToRelative(7f)
                lineToRelative(5.5f, -3.5f)
                close()
            }
        }.build()
        return _Shop2!!
    }

@Suppress("ObjectPropertyName")
private var _Shop2: ImageVector? = null
