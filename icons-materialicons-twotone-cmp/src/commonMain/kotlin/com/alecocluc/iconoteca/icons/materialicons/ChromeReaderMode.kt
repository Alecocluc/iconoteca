package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ChromeReaderMode: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(13f)
                horizontalLineTo(3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(11f, 19f)
                horizontalLineTo(3f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(10f, 0f)
                horizontalLineToRelative(-8f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(13f)
                close()
                moveToRelative(-7f, -9.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(11f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(16f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ChromeReaderMode!!
    }

@Suppress("ObjectPropertyName")
private var _ChromeReaderMode: ImageVector? = null
