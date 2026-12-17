package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.IceSkating: ImageVector
    get() {
        if (_IceSkating != null) {
            return _IceSkating!!
        }
        _IceSkating = ImageVector.Builder(
            name = "IceSkating",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 17f)
                curveToRelative(0f, 1.66f, -1.34f, 3f, -3f, 3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                lineToRelative(-0.01f, -6f)
                lineToRelative(-5.71f, -1.43f)
                arcTo(3f, 3f, 0f, false, true, 11.32f, 9f)
                horizontalLineTo(8f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.02f)
                lineTo(11f, 7f)
                horizontalLineTo(8f)
                verticalLineTo(6f)
                horizontalLineToRelative(3f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(16f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-7f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _IceSkating!!
    }

@Suppress("ObjectPropertyName")
private var _IceSkating: ImageVector? = null
