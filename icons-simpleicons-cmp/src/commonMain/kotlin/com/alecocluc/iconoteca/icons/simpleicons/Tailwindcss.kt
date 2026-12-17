package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tailwindcss: ImageVector
    get() {
        if (_Tailwindcss != null) {
            return _Tailwindcss!!
        }
        _Tailwindcss = ImageVector.Builder(
            name = "Tailwindcss",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.001f, 4.8f)
                curveToRelative(-3.2f, 0f, -5.2f, 1.6f, -6f, 4.8f)
                curveToRelative(1.2f, -1.6f, 2.6f, -2.2f, 4.2f, -1.8f)
                curveToRelative(0.913f, 0.228f, 1.565f, 0.89f, 2.288f, 1.624f)
                curveTo(13.666f, 10.618f, 15.027f, 12f, 18.001f, 12f)
                curveToRelative(3.2f, 0f, 5.2f, -1.6f, 6f, -4.8f)
                curveToRelative(-1.2f, 1.6f, -2.6f, 2.2f, -4.2f, 1.8f)
                curveToRelative(-0.913f, -0.228f, -1.565f, -0.89f, -2.288f, -1.624f)
                curveTo(16.337f, 6.182f, 14.976f, 4.8f, 12.001f, 4.8f)
                close()
                moveTo(6.001f, 12f)
                curveToRelative(-3.2f, 0f, -5.2f, 1.6f, -6f, 4.8f)
                curveToRelative(1.2f, -1.6f, 2.6f, -2.2f, 4.2f, -1.8f)
                curveToRelative(0.913f, 0.228f, 1.565f, 0.89f, 2.288f, 1.624f)
                curveToRelative(1.177f, 1.194f, 2.538f, 2.576f, 5.512f, 2.576f)
                curveToRelative(3.2f, 0f, 5.2f, -1.6f, 6f, -4.8f)
                curveToRelative(-1.2f, 1.6f, -2.6f, 2.2f, -4.2f, 1.8f)
                curveToRelative(-0.913f, -0.228f, -1.565f, -0.89f, -2.288f, -1.624f)
                curveTo(10.337f, 13.382f, 8.976f, 12f, 6.001f, 12f)
                close()
            }
        }.build()
        return _Tailwindcss!!
    }

@Suppress("ObjectPropertyName")
private var _Tailwindcss: ImageVector? = null
