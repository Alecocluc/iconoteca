package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Reasonstudios: ImageVector
    get() {
        if (_Reasonstudios != null) {
            return _Reasonstudios!!
        }
        _Reasonstudios = ImageVector.Builder(
            name = "Reasonstudios",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.49f, 5.114f)
                lineToRelative(8.3f, -4.79f)
                arcToRelative(2.421f, 2.421f, 0f, false, true, 2.39f, -0.017f)
                lineToRelative(0.03f, 0.017f)
                lineToRelative(8.299f, 4.79f)
                curveToRelative(0.74f, 0.427f, 1.2f, 1.212f, 1.211f, 2.065f)
                verticalLineTo(16.79f)
                curveToRelative(0f, 0.854f, -0.451f, 1.645f, -1.184f, 2.08f)
                lineToRelative(-0.027f, 0.016f)
                lineToRelative(-8.299f, 4.79f)
                arcToRelative(2.42f, 2.42f, 0f, false, true, -2.39f, 0.017f)
                lineToRelative(-0.03f, -0.017f)
                lineToRelative(-8.3f, -4.79f)
                arcToRelative(2.421f, 2.421f, 0f, false, true, -1.21f, -2.065f)
                verticalLineTo(7.21f)
                curveToRelative(0f, -0.855f, 0.45f, -1.645f, 1.184f, -2.08f)
                lineToRelative(0.026f, -0.016f)
                lineToRelative(8.3f, -4.79f)
                close()
                moveTo(12f, 4.026f)
                lineTo(5.092f, 8.013f)
                verticalLineToRelative(7.974f)
                lineTo(12f, 19.974f)
                verticalLineTo(12f)
                lineToRelative(6.908f, -3.987f)
                close()
            }
        }.build()
        return _Reasonstudios!!
    }

@Suppress("ObjectPropertyName")
private var _Reasonstudios: ImageVector? = null
