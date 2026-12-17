package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Eslgaming: ImageVector
    get() {
        if (_Eslgaming != null) {
            return _Eslgaming!!
        }
        _Eslgaming = ImageVector.Builder(
            name = "Eslgaming",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.372f, 12f, -12f)
                curveToRelative(0f, -6.627f, -5.373f, -12f, -12f, -12f)
                close()
                moveToRelative(0.455f, 2.163f)
                arcToRelative(9.8f, 9.8f, 0f, false, true, 5.789f, 2.222f)
                lineTo(4.384f, 18.244f)
                arcToRelative(9.862f, 9.862f, 0f, false, true, -1.06f, -1.582f)
                close()
                moveToRelative(7.191f, 3.632f)
                arcToRelative(9.802f, 9.802f, 0f, false, true, 2.192f, 5.806f)
                lineToRelative(-14.45f, 9.1f)
                arcToRelative(9.834f, 9.834f, 0f, false, true, -1.592f, -1.055f)
                close()
                moveToRelative(1.979f, 8.292f)
                curveToRelative(-0.888f, 4.45f, -5.619f, 8.892f, -11.9f, 7.494f)
                close()
            }
        }.build()
        return _Eslgaming!!
    }

@Suppress("ObjectPropertyName")
private var _Eslgaming: ImageVector? = null
