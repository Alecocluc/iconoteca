package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.GppBad: ImageVector
    get() {
        if (_GppBad != null) {
            return _GppBad!!
        }
        _GppBad = ImageVector.Builder(
            name = "GppBad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                lineTo(4f, 5f)
                verticalLineToRelative(6.09f)
                curveToRelative(0f, 5.05f, 3.41f, 9.76f, 8f, 10.91f)
                curveToRelative(4.59f, -1.15f, 8f, -5.86f, 8f, -10.91f)
                verticalLineTo(5f)
                lineToRelative(-8f, -3f)
                close()
                moveToRelative(3.5f, 12.09f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(12f, 13.42f)
                lineTo(9.91f, 15.5f)
                lineTo(8.5f, 14.09f)
                lineTo(10.59f, 12f)
                lineTo(8.5f, 9.91f)
                lineTo(9.91f, 8.5f)
                lineTo(12f, 10.59f)
                lineToRelative(2.09f, -2.09f)
                lineToRelative(1.41f, 1.41f)
                lineTo(13.42f, 12f)
                lineToRelative(2.08f, 2.09f)
                close()
            }
        }.build()
        return _GppBad!!
    }

@Suppress("ObjectPropertyName")
private var _GppBad: ImageVector? = null
