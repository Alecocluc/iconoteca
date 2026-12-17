package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.FontDownload: ImageVector
    get() {
        if (_FontDownload != null) {
            return _FontDownload!!
        }
        _FontDownload = ImageVector.Builder(
            name = "FontDownload",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.93f, 13.5f)
                horizontalLineToRelative(4.14f)
                lineTo(12f, 7.98f)
                close()
                moveTo(20f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-4.05f, 16.5f)
                lineToRelative(-1.14f, -3f)
                horizontalLineTo(9.17f)
                lineToRelative(-1.12f, 3f)
                horizontalLineTo(5.96f)
                lineToRelative(5.11f, -13f)
                horizontalLineToRelative(1.86f)
                lineToRelative(5.11f, 13f)
                horizontalLineToRelative(-2.09f)
                close()
            }
        }.build()
        return _FontDownload!!
    }

@Suppress("ObjectPropertyName")
private var _FontDownload: ImageVector? = null
