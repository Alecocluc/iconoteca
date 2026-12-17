package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ExitToApp: ImageVector
    get() {
        if (_ExitToApp != null) {
            return _ExitToApp!!
        }
        _ExitToApp = ImageVector.Builder(
            name = "ExitToApp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.09f, 15.59f)
                lineTo(11.5f, 17f)
                lineToRelative(5f, -5f)
                lineToRelative(-5f, -5f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(12.67f, 11f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9.67f)
                lineToRelative(-2.58f, 2.59f)
                close()
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(14f)
                horizontalLineTo(5f)
                verticalLineToRelative(-4f)
                horizontalLineTo(3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(18f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _ExitToApp!!
    }

@Suppress("ObjectPropertyName")
private var _ExitToApp: ImageVector? = null
