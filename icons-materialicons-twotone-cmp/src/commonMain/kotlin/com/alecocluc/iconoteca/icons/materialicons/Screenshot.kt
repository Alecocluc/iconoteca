package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Screenshot: ImageVector
    get() {
        if (_Screenshot != null) {
            return _Screenshot!!
        }
        _Screenshot = ImageVector.Builder(
            name = "Screenshot",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 1.01f)
                lineTo(7f, 1f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(18f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, -0.9f, -1.99f, -2f, -1.99f)
                close()
                moveTo(17f, 21f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(0f, -3f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                close()
                moveToRelative(0f, -14f)
                horizontalLineTo(7f)
                verticalLineTo(3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                close()
                moveTo(9.5f, 8.5f)
                horizontalLineTo(12f)
                verticalLineTo(7f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(8.5f)
                close()
                moveTo(12f, 17f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(12f)
                verticalLineTo(17f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(7f, 3f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _Screenshot!!
    }

@Suppress("ObjectPropertyName")
private var _Screenshot: ImageVector? = null
