package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SystemUpdateAlt: ImageVector
    get() {
        if (_SystemUpdateAlt != null) {
            return _SystemUpdateAlt!!
        }
        _SystemUpdateAlt = ImageVector.Builder(
            name = "SystemUpdateAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 16f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(9f)
                horizontalLineTo(8f)
                lineToRelative(4f, 4f)
                close()
                moveToRelative(9f, -13f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(1.99f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(14.03f)
                horizontalLineTo(3f)
                verticalLineTo(4.99f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-9f, 13f)
                lineToRelative(4f, -4f)
                horizontalLineToRelative(-3f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(9f)
                horizontalLineTo(8f)
                lineToRelative(4f, 4f)
                close()
                moveToRelative(9f, -13f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(1.99f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(14.03f)
                horizontalLineTo(3f)
                verticalLineTo(4.99f)
                horizontalLineToRelative(6f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _SystemUpdateAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SystemUpdateAlt: ImageVector? = null
