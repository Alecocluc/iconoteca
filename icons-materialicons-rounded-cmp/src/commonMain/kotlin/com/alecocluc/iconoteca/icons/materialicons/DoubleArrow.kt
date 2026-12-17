package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.DoubleArrow: ImageVector
    get() {
        if (_DoubleArrow != null) {
            return _DoubleArrow!!
        }
        _DoubleArrow = ImageVector.Builder(
            name = "DoubleArrow",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.08f, 11.42f)
                lineToRelative(-4.04f, -5.65f)
                curveToRelative(-0.34f, -0.48f, -0.89f, -0.77f, -1.48f, -0.77f)
                curveToRelative(-1.49f, 0f, -2.35f, 1.68f, -1.49f, 2.89f)
                lineTo(16f, 12f)
                lineToRelative(-2.93f, 4.11f)
                curveToRelative(-0.87f, 1.21f, 0f, 2.89f, 1.49f, 2.89f)
                curveToRelative(0.59f, 0f, 1.15f, -0.29f, 1.49f, -0.77f)
                lineToRelative(4.04f, -5.65f)
                curveToRelative(0.24f, -0.35f, 0.24f, -0.81f, -0.01f, -1.16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.08f, 11.42f)
                lineTo(9.05f, 5.77f)
                curveTo(8.7f, 5.29f, 8.15f, 5f, 7.56f, 5f)
                curveTo(6.07f, 5f, 5.2f, 6.68f, 6.07f, 7.89f)
                lineTo(9f, 12f)
                lineToRelative(-2.93f, 4.11f)
                curveTo(5.2f, 17.32f, 6.07f, 19f, 7.56f, 19f)
                curveToRelative(0.59f, 0f, 1.15f, -0.29f, 1.49f, -0.77f)
                lineToRelative(4.04f, -5.65f)
                curveToRelative(0.24f, -0.35f, 0.24f, -0.81f, -0.01f, -1.16f)
                close()
            }
        }.build()
        return _DoubleArrow!!
    }

@Suppress("ObjectPropertyName")
private var _DoubleArrow: ImageVector? = null
