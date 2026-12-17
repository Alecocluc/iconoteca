package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.ChromeReaderMode: ImageVector
    get() {
        if (_ChromeReaderMode != null) {
            return _ChromeReaderMode!!
        }
        _ChromeReaderMode = ImageVector.Builder(
            name = "ChromeReaderMode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 12f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, -2.5f)
                horizontalLineToRelative(7f)
                verticalLineTo(11f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, 5f)
                horizontalLineToRelative(7f)
                verticalLineTo(16f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(21f, 4f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 15f)
                horizontalLineToRelative(-9f)
                verticalLineTo(6f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(13f)
                close()
            }
        }.build()
        return _ChromeReaderMode!!
    }

@Suppress("ObjectPropertyName")
private var _ChromeReaderMode: ImageVector? = null
