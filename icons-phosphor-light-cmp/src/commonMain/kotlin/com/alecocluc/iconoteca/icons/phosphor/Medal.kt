package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Medal: ImageVector
    get() {
        if (_Medal != null) {
            return _Medal!!
        }
        _Medal = ImageVector.Builder(
            name = "Medal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 96f)
                arcTo(86f, 86f, 0f, true, false, 74f, 162.87f)
                verticalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 2.85f, 5.1f)
                arcTo(5.93f, 5.93f, 0f, false, false, 80f, 246f)
                arcToRelative(6f, 6f, 0f, false, false, 2.68f, -0.63f)
                lineTo(128f, 222.71f)
                lineToRelative(45.33f, 22.66f)
                arcTo(6f, 6f, 0f, false, false, 182f, 240f)
                verticalLineTo(162.87f)
                arcTo(85.87f, 85.87f, 0f, false, false, 214f, 96f)
                close()
                moveTo(54f, 96f)
                arcToRelative(74f, 74f, 0f, true, true, 74f, 74f)
                arcTo(74.09f, 74.09f, 0f, false, true, 54f, 96f)
                close()
                moveTo(170f, 230.29f)
                lineToRelative(-39.33f, -19.66f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 0f)
                lineTo(86f, 230.29f)
                verticalLineTo(171f)
                arcToRelative(85.75f, 85.75f, 0f, false, false, 84f, 0f)
                close()
                moveTo(128f, 150f)
                arcTo(54f, 54f, 0f, true, false, 74f, 96f)
                arcTo(54.06f, 54.06f, 0f, false, false, 128f, 150f)
                close()
                moveToRelative(0f, -96f)
                arcTo(42f, 42f, 0f, true, true, 86f, 96f)
                arcTo(42f, 42f, 0f, false, true, 128f, 54f)
                close()
            }
        }.build()
        return _Medal!!
    }

@Suppress("ObjectPropertyName")
private var _Medal: ImageVector? = null
