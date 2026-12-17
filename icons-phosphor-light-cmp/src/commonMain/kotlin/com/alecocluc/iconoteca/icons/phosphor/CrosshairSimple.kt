package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CrosshairSimple: ImageVector
    get() {
        if (_CrosshairSimple != null) {
            return _CrosshairSimple!!
        }
        _CrosshairSimple = ImageVector.Builder(
            name = "CrosshairSimple",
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
                moveToRelative(6f, 191.8f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(33.8f)
                arcTo(90.15f, 90.15f, 0f, false, true, 38.2f, 134f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(38.2f)
                arcTo(90.15f, 90.15f, 0f, false, true, 122f, 38.2f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(38.2f)
                arcTo(90.15f, 90.15f, 0f, false, true, 217.8f, 122f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(33.8f)
                arcTo(90.15f, 90.15f, 0f, false, true, 134f, 217.8f)
                close()
            }
        }.build()
        return _CrosshairSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CrosshairSimple: ImageVector? = null
