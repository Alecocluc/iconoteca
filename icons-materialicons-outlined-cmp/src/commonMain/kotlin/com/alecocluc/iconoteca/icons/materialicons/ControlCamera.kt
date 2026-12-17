package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.ControlCamera: ImageVector
    get() {
        if (_ControlCamera != null) {
            return _ControlCamera!!
        }
        _ControlCamera = ImageVector.Builder(
            name = "ControlCamera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.54f, 8.46f)
                lineTo(2f, 12f)
                lineToRelative(3.54f, 3.54f)
                lineToRelative(1.76f, -1.77f)
                lineTo(5.54f, 12f)
                lineToRelative(1.76f, -1.77f)
                close()
                moveToRelative(6.46f, 10f)
                lineToRelative(-1.77f, -1.76f)
                lineToRelative(-1.77f, 1.76f)
                lineTo(12f, 22f)
                lineToRelative(3.54f, -3.54f)
                lineToRelative(-1.77f, -1.76f)
                close()
                moveToRelative(6.46f, -10f)
                lineToRelative(-1.76f, 1.77f)
                lineTo(18.46f, 12f)
                lineToRelative(-1.76f, 1.77f)
                lineToRelative(1.76f, 1.77f)
                lineTo(22f, 12f)
                close()
                moveToRelative(-10f, -2.92f)
                lineToRelative(1.77f, 1.76f)
                lineTo(12f, 5.54f)
                lineToRelative(1.77f, 1.76f)
                lineToRelative(1.77f, -1.76f)
                lineTo(12f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 12f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                close()
            }
        }.build()
        return _ControlCamera!!
    }

@Suppress("ObjectPropertyName")
private var _ControlCamera: ImageVector? = null
