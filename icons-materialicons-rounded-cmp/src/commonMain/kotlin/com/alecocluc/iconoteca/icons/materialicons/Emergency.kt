package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Emergency: ImageVector
    get() {
        if (_Emergency != null) {
            return _Emergency!!
        }
        _Emergency = ImageVector.Builder(
            name = "Emergency",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.29f, 8.37f)
                lineToRelative(-1f, -1.73f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -1.37f, -0.37f)
                lineTo(14f, 8.54f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4.54f)
                lineTo(6.07f, 6.27f)
                arcToRelative(0.993f, 0.993f, 0f, false, false, -1.36f, 0.36f)
                lineToRelative(-1f, 1.73f)
                curveToRelative(-0.28f, 0.48f, -0.12f, 1.1f, 0.36f, 1.37f)
                lineTo(8f, 12f)
                lineToRelative(-3.93f, 2.27f)
                curveToRelative(-0.48f, 0.28f, -0.64f, 0.89f, -0.37f, 1.37f)
                lineToRelative(1f, 1.73f)
                curveToRelative(0.28f, 0.48f, 0.89f, 0.64f, 1.37f, 0.37f)
                lineTo(10f, 15.46f)
                verticalLineTo(20f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(2f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-4.54f)
                lineToRelative(3.93f, 2.27f)
                curveToRelative(0.48f, 0.28f, 1.09f, 0.11f, 1.37f, -0.37f)
                lineToRelative(1f, -1.73f)
                curveToRelative(0.28f, -0.48f, 0.11f, -1.09f, -0.37f, -1.37f)
                lineTo(16f, 12f)
                lineToRelative(3.93f, -2.27f)
                curveToRelative(0.48f, -0.27f, 0.64f, -0.89f, 0.36f, -1.36f)
                close()
            }
        }.build()
        return _Emergency!!
    }

@Suppress("ObjectPropertyName")
private var _Emergency: ImageVector? = null
