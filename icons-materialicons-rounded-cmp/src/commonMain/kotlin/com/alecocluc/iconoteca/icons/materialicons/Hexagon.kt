package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Hexagon: ImageVector
    get() {
        if (_Hexagon != null) {
            return _Hexagon!!
        }
        _Hexagon = ImageVector.Builder(
            name = "Hexagon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.05f, 3f)
                horizontalLineToRelative(-8.1f)
                curveToRelative(-0.71f, 0f, -1.37f, 0.38f, -1.73f, 1f)
                lineToRelative(-4.04f, 7f)
                curveToRelative(-0.36f, 0.62f, -0.36f, 1.38f, 0f, 2f)
                lineToRelative(4.04f, 7f)
                curveToRelative(0.36f, 0.62f, 1.02f, 1f, 1.73f, 1f)
                horizontalLineToRelative(8.09f)
                curveToRelative(0.71f, 0f, 1.37f, -0.38f, 1.73f, -1f)
                lineToRelative(4.04f, -7f)
                curveToRelative(0.36f, -0.62f, 0.36f, -1.38f, 0f, -2f)
                lineToRelative(-4.04f, -7f)
                curveToRelative(-0.35f, -0.62f, -1.01f, -1f, -1.72f, -1f)
                close()
            }
        }.build()
        return _Hexagon!!
    }

@Suppress("ObjectPropertyName")
private var _Hexagon: ImageVector? = null
