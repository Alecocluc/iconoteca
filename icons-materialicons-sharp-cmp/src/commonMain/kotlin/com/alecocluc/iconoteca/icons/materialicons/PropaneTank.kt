package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PropaneTank: ImageVector
    get() {
        if (_PropaneTank != null) {
            return _PropaneTank!!
        }
        _PropaneTank = ImageVector.Builder(
            name = "PropaneTank",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 15f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 2.21f, 1.79f, 4f, 4f, 4f)
                horizontalLineToRelative(8f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(16f, -2f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.86f, -1.28f, -3.41f, -3f, -3.86f)
                verticalLineTo(2f)
                horizontalLineTo(7f)
                verticalLineToRelative(4.14f)
                curveToRelative(-1.72f, 0.45f, -3f, 2f, -3f, 3.86f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(16f)
                close()
                moveTo(9f, 4f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-2f)
                verticalLineTo(5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                verticalLineTo(4f)
                close()
            }
        }.build()
        return _PropaneTank!!
    }

@Suppress("ObjectPropertyName")
private var _PropaneTank: ImageVector? = null
