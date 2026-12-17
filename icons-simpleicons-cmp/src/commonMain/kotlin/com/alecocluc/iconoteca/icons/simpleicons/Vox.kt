package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vox: ImageVector
    get() {
        if (_Vox != null) {
            return _Vox!!
        }
        _Vox = ImageVector.Builder(
            name = "Vox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8.198f)
                lineToRelative(4.182f, 7.604f)
                horizontalLineToRelative(2.442f)
                lineTo(8.15f, 13.07f)
                arcToRelative(4.276f, 4.276f, 0f, false, true, 2.054f, -4.872f)
                horizontalLineTo(7.112f)
                lineToRelative(-1.677f, 3.216f)
                lineToRelative(-1.706f, -3.216f)
                close()
                moveToRelative(14.342f, 0f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, 1.923f, 2.206f)
                curveToRelative(0.784f, 2.081f, -0.098f, 4.415f, -2.145f, 5.398f)
                horizontalLineToRelative(2.767f)
                lineToRelative(1.564f, -1.754f)
                lineToRelative(1.42f, 1.754f)
                horizontalLineTo(24f)
                lineToRelative(-3.505f, -4.032f)
                lineToRelative(3.088f, -3.572f)
                horizontalLineTo(19.41f)
                lineToRelative(-0.952f, 1.249f)
                lineToRelative(-0.931f, -1.249f)
                close()
                moveToRelative(-2.09f, 1.596f)
                curveToRelative(-0.949f, 0f, -1.913f, 0.69f, -2.074f, 1.775f)
                arcToRelative(2.132f, 2.132f, 0f, false, false, 2.064f, 2.483f)
                curveToRelative(1.268f, 0.01f, 2.192f, -1.126f, 2.156f, -2.18f)
                curveToRelative(-0.013f, -1.015f, -0.877f, -2.08f, -2.146f, -2.078f)
                close()
            }
        }.build()
        return _Vox!!
    }

@Suppress("ObjectPropertyName")
private var _Vox: ImageVector? = null
