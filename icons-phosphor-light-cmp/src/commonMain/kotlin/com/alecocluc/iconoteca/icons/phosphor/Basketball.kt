package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Basketball: ImageVector
    get() {
        if (_Basketball != null) {
            return _Basketball!!
        }
        _Basketball = ImageVector.Builder(
            name = "Basketball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveTo(60f, 69.09f)
                arcTo(89.23f, 89.23f, 0f, false, true, 81.78f, 122f)
                horizontalLineTo(38.2f)
                arcTo(89.65f, 89.65f, 0f, false, true, 60f, 69.09f)
                close()
                moveTo(38.2f, 134f)
                horizontalLineTo(81.78f)
                arcTo(89.23f, 89.23f, 0f, false, true, 60f, 186.91f)
                arcTo(89.65f, 89.65f, 0f, false, true, 38.2f, 134f)
                close()
                moveTo(122f, 217.8f)
                arcToRelative(89.66f, 89.66f, 0f, false, true, -53.5f, -22.34f)
                arcTo(101.18f, 101.18f, 0f, false, false, 93.82f, 134f)
                horizontalLineTo(122f)
                close()
                moveToRelative(0f, -95.8f)
                horizontalLineTo(93.82f)
                arcTo(101.18f, 101.18f, 0f, false, false, 68.5f, 60.54f)
                arcTo(89.66f, 89.66f, 0f, false, true, 122f, 38.2f)
                close()
                moveToRelative(95.8f, 0f)
                horizontalLineTo(174.22f)
                arcTo(89.23f, 89.23f, 0f, false, true, 196f, 69.09f)
                arcTo(89.65f, 89.65f, 0f, false, true, 217.8f, 122f)
                close()
                moveTo(134f, 38.2f)
                arcToRelative(89.66f, 89.66f, 0f, false, true, 53.5f, 22.34f)
                arcTo(101.18f, 101.18f, 0f, false, false, 162.18f, 122f)
                horizontalLineTo(134f)
                close()
                moveToRelative(0f, 179.6f)
                verticalLineTo(134f)
                horizontalLineToRelative(28.18f)
                arcToRelative(101.18f, 101.18f, 0f, false, false, 25.32f, 61.46f)
                arcTo(89.66f, 89.66f, 0f, false, true, 134f, 217.8f)
                close()
                moveToRelative(62f, -30.89f)
                arcTo(89.23f, 89.23f, 0f, false, true, 174.22f, 134f)
                horizontalLineTo(217.8f)
                arcTo(89.65f, 89.65f, 0f, false, true, 196f, 186.91f)
                close()
            }
        }.build()
        return _Basketball!!
    }

@Suppress("ObjectPropertyName")
private var _Basketball: ImageVector? = null
