package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.RestartAlt: ImageVector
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
                moveTo(6f, 13f)
                curveToRelative(0f, -1.65f, 0.67f, -3.15f, 1.76f, -4.24f)
                lineTo(6.34f, 7.34f)
                arcTo(8.014f, 8.014f, 0f, false, false, 4f, 13f)
                curveToRelative(0f, 4.08f, 3.05f, 7.44f, 7f, 7.93f)
                verticalLineToRelative(-2.02f)
                curveToRelative(-2.83f, -0.48f, -5f, -2.94f, -5f, -5.91f)
                close()
                moveToRelative(14f, 0f)
                curveToRelative(0f, -4.42f, -3.58f, -8f, -8f, -8f)
                curveToRelative(-0.06f, 0f, -0.12f, 0.01f, -0.18f, 0.01f)
                lineToRelative(1.09f, -1.09f)
                lineTo(11.5f, 2.5f)
                lineTo(8f, 6f)
                lineToRelative(3.5f, 3.5f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.08f, -1.08f)
                curveToRelative(0.06f, 0f, 0.12f, -0.01f, 0.17f, -0.01f)
                curveToRelative(3.31f, 0f, 6f, 2.69f, 6f, 6f)
                curveToRelative(0f, 2.97f, -2.17f, 5.43f, -5f, 5.91f)
                verticalLineToRelative(2.02f)
                curveToRelative(3.95f, -0.49f, 7f, -3.85f, 7f, -7.93f)
                close()
            }
        }.build()
        return _RestartAlt!!
    }

@Suppress("ObjectPropertyName")
private var _RestartAlt: ImageVector? = null
