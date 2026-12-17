package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Info: ImageVector
    get() {
        if (_Info != null) {
            return _Info!!
        }
        _Info = ImageVector.Builder(
            name = "Info",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(142f, 176f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(128f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                arcTo(6f, 6f, 0f, false, true, 142f, 176f)
                close()
                moveTo(124f, 94f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 124f, 94f)
                close()
                moveToRelative(106f, 34f)
                arcTo(102f, 102f, 0f, true, true, 128f, 26f)
                arcTo(102.12f, 102.12f, 0f, false, true, 230f, 128f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(90f, 90f, 0f, true, false, -90f, 90f)
                arcTo(90.1f, 90.1f, 0f, false, false, 218f, 128f)
                close()
            }
        }.build()
        return _Info!!
    }

@Suppress("ObjectPropertyName")
private var _Info: ImageVector? = null
