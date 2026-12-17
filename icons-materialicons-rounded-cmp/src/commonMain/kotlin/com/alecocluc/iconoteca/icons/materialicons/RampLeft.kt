package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RampLeft: ImageVector
    get() {
        if (_RampLeft != null) {
            return _RampLeft!!
        }
        _RampLeft = ImageVector.Builder(
            name = "RampLeft",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 21f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                verticalLineTo(6.83f)
                lineToRelative(-0.88f, 0.88f)
                arcTo(0.996f, 0.996f, 0f, true, true, 8.71f, 6.3f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineTo(15.3f, 6.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, -1.41f, 1.41f)
                lineTo(13f, 6.83f)
                verticalLineTo(9f)
                curveToRelative(0f, 3.62f, 2.89f, 6.22f, 4.97f, 7.62f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, 0.14f, 1.53f)
                curveToRelative(-0.33f, 0.33f, -0.87f, 0.4f, -1.26f, 0.13f)
                curveToRelative(-1.59f, -1.06f, -2.89f, -2.28f, -3.85f, -3.59f)
                verticalLineToRelative(5.3f)
                curveToRelative(0f, 0.56f, -0.45f, 1.01f, -1f, 1.01f)
                close()
            }
        }.build()
        return _RampLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RampLeft: ImageVector? = null
