package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Umami: ImageVector
    get() {
        if (_Umami != null) {
            return _Umami!!
        }
        _Umami = ImageVector.Builder(
            name = "Umami",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.203f, 8.611f)
                horizontalLineTo(0.857f)
                arcToRelative(0.845f, 0.845f, 0f, false, false, -0.841f, 0.841f)
                verticalLineToRelative(0.858f)
                arcToRelative(13.31f, 13.31f, 0f, false, false, -0.016f, 0.6f)
                curveToRelative(0f, 6.627f, 5.373f, 12f, 12f, 12f)
                curveToRelative(6.527f, 0f, 11.837f, -5.212f, 11.996f, -11.701f)
                curveToRelative(0f, -0.025f, 0.004f, -0.05f, 0.004f, -0.075f)
                verticalLineTo(9.452f)
                arcToRelative(0.845f, 0.845f, 0f, false, false, -0.841f, -0.841f)
                horizontalLineToRelative(-1.346f)
                curveToRelative(-1.159f, -4.329f, -5.112f, -7.521f, -9.805f, -7.521f)
                curveToRelative(-4.692f, 0f, -8.645f, 3.192f, -9.805f, 7.521f)
                close()
                moveToRelative(18.444f, 0f)
                horizontalLineTo(3.37f)
                curveToRelative(1.127f, -3.702f, 4.57f, -6.399f, 8.638f, -6.399f)
                curveToRelative(4.069f, 0f, 7.512f, 2.697f, 8.639f, 6.399f)
                close()
            }
        }.build()
        return _Umami!!
    }

@Suppress("ObjectPropertyName")
private var _Umami: ImageVector? = null
