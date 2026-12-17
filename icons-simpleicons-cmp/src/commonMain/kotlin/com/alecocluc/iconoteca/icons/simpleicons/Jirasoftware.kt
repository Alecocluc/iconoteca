package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jirasoftware: ImageVector
    get() {
        if (_Jirasoftware != null) {
            return _Jirasoftware!!
        }
        _Jirasoftware = ImageVector.Builder(
            name = "Jirasoftware",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.004f, 0f)
                curveToRelative(-2.35f, 2.395f, -2.365f, 6.185f, 0.133f, 8.585f)
                lineToRelative(3.412f, 3.413f)
                lineToRelative(-3.197f, 3.198f)
                arcToRelative(6.501f, 6.501f, 0f, false, true, 1.412f, 7.04f)
                lineToRelative(9.566f, -9.566f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0f, -1.344f)
                lineTo(12.004f, 0f)
                close()
                moveToRelative(-1.748f, 1.74f)
                lineTo(0.67f, 11.327f)
                arcToRelative(0.95f, 0.95f, 0f, false, false, 0f, 1.344f)
                curveTo(4.45f, 16.44f, 8.22f, 20.244f, 12f, 24f)
                curveToRelative(2.295f, -2.298f, 2.395f, -6.096f, -0.08f, -8.533f)
                lineToRelative(-3.47f, -3.469f)
                lineToRelative(3.2f, -3.2f)
                curveToRelative(-1.918f, -1.955f, -2.363f, -4.725f, -1.394f, -7.057f)
                close()
            }
        }.build()
        return _Jirasoftware!!
    }

@Suppress("ObjectPropertyName")
private var _Jirasoftware: ImageVector? = null
