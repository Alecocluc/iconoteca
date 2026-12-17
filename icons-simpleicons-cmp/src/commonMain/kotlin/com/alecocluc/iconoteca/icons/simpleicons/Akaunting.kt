package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Akaunting: ImageVector
    get() {
        if (_Akaunting != null) {
            return _Akaunting!!
        }
        _Akaunting = ImageVector.Builder(
            name = "Akaunting",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.146f, 18.673f)
                arcToRelative(7.352f, 7.352f, 0f, false, true, -3.148f, 0.704f)
                arcToRelative(7.344f, 7.344f, 0f, false, true, -4.538f, -1.561f)
                lineToRelative(-3.013f, 3.511f)
                arcTo(11.956f, 11.956f, 0f, false, false, 11.998f, 24f)
                curveToRelative(1.913f, 0f, 3.721f, -0.448f, 5.326f, -1.244f)
                lineToRelative(-2.178f, -4.083f)
                close()
                moveToRelative(4.229f, 2.792f)
                verticalLineTo(24f)
                horizontalLineToRelative(4.623f)
                verticalLineTo(12f)
                curveToRelative(0f, -6.627f, -5.372f, -12f, -12f, -12f)
                curveTo(5.473f, 0f, 0.165f, 5.208f, 0.002f, 11.693f)
                horizontalLineToRelative(4.626f)
                arcToRelative(7.377f, 7.377f, 0f, true, true, 11.034f, 6.711f)
                lineToRelative(2.177f, 4.081f)
                arcToRelative(12f, 12f, 0f, false, false, 1.536f, -1.02f)
                close()
                moveTo(7.016f, 17.44f)
                arcToRelative(7.352f, 7.352f, 0f, false, true, -2.389f, -5.165f)
                horizontalLineTo(0.002f)
                arcToRelative(11.97f, 11.97f, 0f, false, false, 4.002f, 8.675f)
                lineToRelative(3.012f, -3.51f)
                close()
            }
        }.build()
        return _Akaunting!!
    }

@Suppress("ObjectPropertyName")
private var _Akaunting: ImageVector? = null
