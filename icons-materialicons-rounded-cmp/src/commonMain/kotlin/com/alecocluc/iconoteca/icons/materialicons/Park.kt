package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Park: ImageVector
    get() {
        if (_Park != null) {
            return _Park!!
        }
        _Park = ImageVector.Builder(
            name = "Park",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.96f, 12f)
                horizontalLineToRelative(0.08f)
                curveToRelative(0.81f, 0f, 1.28f, -0.91f, 0.82f, -1.57f)
                lineToRelative(-5.08f, -7.25f)
                arcToRelative(1f, 1f, 0f, false, false, -1.64f, 0f)
                lineTo(6.1f, 10.43f)
                curveToRelative(-0.46f, 0.66f, 0.02f, 1.57f, 0.83f, 1.57f)
                horizontalLineToRelative(0.04f)
                lineToRelative(-2.9f, 4.46f)
                curveToRelative(-0.44f, 0.66f, 0.04f, 1.54f, 0.84f, 1.54f)
                horizontalLineToRelative(5.08f)
                verticalLineToRelative(2.02f)
                curveToRelative(0f, 1.09f, 0.89f, 1.98f, 1.98f, 1.98f)
                curveToRelative(1.09f, 0f, 1.98f, -0.89f, 1.98f, -1.98f)
                verticalLineTo(18f)
                horizontalLineToRelative(5.15f)
                curveToRelative(0.8f, 0f, 1.28f, -0.89f, 0.83f, -1.55f)
                lineTo(16.96f, 12f)
                close()
            }
        }.build()
        return _Park!!
    }

@Suppress("ObjectPropertyName")
private var _Park: ImageVector? = null
