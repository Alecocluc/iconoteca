package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tomtom: ImageVector
    get() {
        if (_Tomtom != null) {
            return _Tomtom!!
        }
        _Tomtom = ImageVector.Builder(
            name = "Tomtom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 12.584f)
                arcToRelative(4.325f, 4.325f, 0f, false, true, -4.32f, -4.32f)
                arcTo(4.325f, 4.325f, 0f, false, true, 12f, 3.944f)
                arcToRelative(4.325f, 4.325f, 0f, false, true, 4.32f, 4.32f)
                arcToRelative(4.325f, 4.325f, 0f, false, true, -4.32f, 4.32f)
                close()
                moveTo(12f, 0f)
                curveTo(7.443f, 0f, 3.736f, 3.707f, 3.736f, 8.264f)
                curveToRelative(0f, 4.557f, 3.707f, 8.264f, 8.264f, 8.264f)
                curveToRelative(4.557f, 0f, 8.264f, -3.707f, 8.264f, -8.264f)
                curveTo(20.264f, 3.707f, 16.557f, 0f, 12f, 0f)
                moveToRelative(0f, 24f)
                lineToRelative(3.167f, -5.486f)
                horizontalLineTo(8.833f)
                close()
            }
        }.build()
        return _Tomtom!!
    }

@Suppress("ObjectPropertyName")
private var _Tomtom: ImageVector? = null
