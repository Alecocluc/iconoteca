package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Done: ImageVector
    get() {
        if (_Done != null) {
            return _Done!!
        }
        _Done = ImageVector.Builder(
            name = "Done",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9f, 16.2f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, -1.4f, 0f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, 1.4f)
                lineToRelative(4.19f, 4.19f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(20.3f, 7.7f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, 0f, -1.4f)
                arcToRelative(0.984f, 0.984f, 0f, false, false, -1.4f, 0f)
                lineTo(9f, 16.2f)
                close()
            }
        }.build()
        return _Done!!
    }

@Suppress("ObjectPropertyName")
private var _Done: ImageVector? = null
