package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RampRight: ImageVector
    get() {
        if (_RampRight != null) {
            return _RampRight!!
        }
        _RampRight = ImageVector.Builder(
            name = "RampRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(6.83f)
                lineToRelative(0.88f, 0.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 3.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(8.71f, 6.29f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, 1.41f)
                lineToRelative(0.88f, -0.87f)
                verticalLineTo(9f)
                curveToRelative(0f, 3.62f, -2.89f, 6.22f, -4.97f, 7.62f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -0.14f, 1.53f)
                curveToRelative(0.33f, 0.33f, 0.87f, 0.4f, 1.26f, 0.13f)
                curveTo(8.74f, 17.22f, 10.04f, 16f, 11f, 14.69f)
                verticalLineToRelative(5.3f)
                curveToRelative(0f, 0.56f, 0.45f, 1.01f, 1f, 1.01f)
                close()
            }
        }.build()
        return _RampRight!!
    }

@Suppress("ObjectPropertyName")
private var _RampRight: ImageVector? = null
