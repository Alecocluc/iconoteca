package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Webgpu: ImageVector
    get() {
        if (_Webgpu != null) {
            return _Webgpu!!
        }
        _Webgpu = ImageVector.Builder(
            name = "Webgpu",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0f, 4.784f)
                lineToRelative(8.652f, 14.432f)
                lineToRelative(8.652f, -14.432f)
                close()
                moveToRelative(22.032f, 0.145f)
                lineTo(20.07f, 8.202f)
                horizontalLineTo(24f)
                lineTo(22.032f, 4.93f)
                close()
                moveToRelative(-4.46f, 0f)
                lineToRelative(-4.192f, 6.993f)
                horizontalLineToRelative(8.384f)
                close()
                moveToRelative(2.498f, 3.575f)
                lineToRelative(1.962f, 3.273f)
                lineTo(24f, 8.504f)
                close()
                moveToRelative(-6.69f, 3.72f)
                lineToRelative(4.192f, 6.992f)
                lineToRelative(4.192f, -6.992f)
                close()
            }
        }.build()
        return _Webgpu!!
    }

@Suppress("ObjectPropertyName")
private var _Webgpu: ImageVector? = null
