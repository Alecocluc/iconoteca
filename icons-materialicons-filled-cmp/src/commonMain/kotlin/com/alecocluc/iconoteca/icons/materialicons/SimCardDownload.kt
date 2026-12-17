package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SimCardDownload: ImageVector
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
                moveToRelative(-6f, 15f)
                lineToRelative(-4f, -4f)
                horizontalLineToRelative(3f)
                verticalLineTo(9.02f)
                lineTo(13f, 9f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(3f)
                lineToRelative(-4f, 4f)
                close()
            }
        }.build()
        return _SimCardDownload!!
    }

@Suppress("ObjectPropertyName")
private var _SimCardDownload: ImageVector? = null
