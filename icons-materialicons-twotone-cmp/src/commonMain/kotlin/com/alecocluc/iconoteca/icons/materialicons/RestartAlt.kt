package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RestartAlt: ImageVector
    get() {
        if (_RestartAlt != null) {
            return _RestartAlt!!
        }
        _RestartAlt = ImageVector.Builder(
            name = "RestartAlt",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                verticalLineTo(2f)
                lineTo(8f, 6f)
                lineToRelative(4f, 4f)
                verticalLineTo(7f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                curveToRelative(0f, 2.97f, -2.17f, 5.43f, -5f, 5.91f)
                verticalLineToRelative(2.02f)
                curveToRelative(3.95f, -0.49f, 7f, -3.85f, 7f, -7.93f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(-6f, 8f)
                curveToRelative(0f, -1.65f, 0.67f, -3.15f, 1.76f, -4.24f)
                lineTo(6.34f, 7.34f)
                arcTo(8.014f, 8.014f, 0f, false, false, 4f, 13f)
                curveToRelative(0f, 4.08f, 3.05f, 7.44f, 7f, 7.93f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-2.83f, -0.48f, -5f, -2.94f, -5f, -5.91f)
                close()
            }
        }.build()
        return _RestartAlt!!
    }

@Suppress("ObjectPropertyName")
private var _RestartAlt: ImageVector? = null
