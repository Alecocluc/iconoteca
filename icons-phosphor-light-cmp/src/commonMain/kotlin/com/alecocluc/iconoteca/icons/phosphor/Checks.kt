package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Checks: ImageVector
    get() {
        if (_Checks != null) {
            return _Checks!!
        }
        _Checks = ImageVector.Builder(
            name = "Checks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148.2f, 84.28f)
                lineToRelative(-89.6f, 88f)
                arcToRelative(6f, 6f, 0f, false, true, -8.4f, 0f)
                lineTo(11.8f, 134.57f)
                arcTo(6f, 6f, 0f, true, true, 20.2f, 126f)
                lineToRelative(34.2f, 33.58f)
                lineToRelative(85.4f, -83.87f)
                arcToRelative(6f, 6f, 0f, true, true, 8.4f, 8.56f)
                close()
                moveToRelative(96.08f, -8.48f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -0.08f)
                lineToRelative(-85.4f, 83.87f)
                lineToRelative(-20.23f, -19.87f)
                arcToRelative(6f, 6f, 0f, true, false, -8.41f, 8.56f)
                lineToRelative(24.44f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.4f, 0f)
                lineToRelative(89.6f, -88f)
                arcTo(6f, 6f, 0f, false, false, 244.28f, 75.8f)
                close()
            }
        }.build()
        return _Checks!!
    }

@Suppress("ObjectPropertyName")
private var _Checks: ImageVector? = null
