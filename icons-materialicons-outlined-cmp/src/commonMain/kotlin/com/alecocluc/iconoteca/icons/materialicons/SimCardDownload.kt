package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SimCardDownload: ImageVector
    get() {
        if (_SimCardDownload != null) {
            return _SimCardDownload!!
        }
        _SimCardDownload = ImageVector.Builder(
            name = "SimCardDownload",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 2f)
                horizontalLineToRelative(-8f)
                lineTo(4f, 8f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 2f)
                verticalLineToRelative(16f)
                horizontalLineTo(6f)
                verticalLineTo(8.83f)
                lineTo(10.83f, 4f)
                horizontalLineTo(18f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16f, 13f)
                lineToRelative(-4f, 4f)
                lineToRelative(-4f, -4f)
                lineToRelative(1.41f, -1.41f)
                lineTo(11f, 13.17f)
                verticalLineTo(9.02f)
                lineTo(13f, 9f)
                verticalLineToRelative(4.17f)
                lineToRelative(1.59f, -1.59f)
                lineTo(16f, 13f)
                close()
            }
        }.build()
        return _SimCardDownload!!
    }

@Suppress("ObjectPropertyName")
private var _SimCardDownload: ImageVector? = null
