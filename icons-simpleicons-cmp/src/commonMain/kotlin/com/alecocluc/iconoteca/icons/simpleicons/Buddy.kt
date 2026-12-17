package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Buddy: ImageVector
    get() {
        if (_Buddy != null) {
            return _Buddy!!
        }
        _Buddy = ImageVector.Builder(
            name = "Buddy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.7f, 5.307f)
                lineTo(12.945f, 0.253f)
                arcToRelative(1.892f, 1.892f, 0f, false, false, -1.891f, 0f)
                lineTo(2.299f, 5.306f)
                arcToRelative(1.892f, 1.892f, 0f, false, false, -0.945f, 1.638f)
                verticalLineToRelative(10.11f)
                curveToRelative(0f, 0.675f, 0.36f, 1.3f, 0.945f, 1.637f)
                lineToRelative(8.756f, 5.056f)
                arcToRelative(1.892f, 1.892f, 0f, false, false, 1.89f, 0f)
                lineToRelative(8.756f, -5.055f)
                curveToRelative(0.585f, -0.338f, 0.945f, -0.962f, 0.945f, -1.638f)
                verticalLineTo(6.945f)
                curveToRelative(0f, -0.675f, -0.36f, -1.3f, -0.945f, -1.638f)
                close()
                moveToRelative(-7.45f, 7.753f)
                lineToRelative(-3.805f, 3.804f)
                lineToRelative(-1.351f, -1.351f)
                lineToRelative(3.804f, -3.805f)
                lineToRelative(-3.804f, -3.806f)
                lineToRelative(1.35f, -1.35f)
                lineToRelative(3.805f, 3.805f)
                lineToRelative(1.351f, 1.35f)
                lineToRelative(-1.35f, 1.353f)
                close()
            }
        }.build()
        return _Buddy!!
    }

@Suppress("ObjectPropertyName")
private var _Buddy: ImageVector? = null
