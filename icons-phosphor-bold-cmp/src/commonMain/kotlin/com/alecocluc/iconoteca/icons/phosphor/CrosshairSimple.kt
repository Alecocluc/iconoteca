package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CrosshairSimple: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(12f, 191.13f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(27.13f)
                arcTo(84.18f, 84.18f, 0f, false, true, 44.87f, 140f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(44.87f)
                arcTo(84.18f, 84.18f, 0f, false, true, 116f, 44.87f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44.87f)
                arcTo(84.18f, 84.18f, 0f, false, true, 211.13f, 116f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(27.13f)
                arcTo(84.18f, 84.18f, 0f, false, true, 140f, 211.13f)
                close()
            }
        }.build()
        return _CrosshairSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CrosshairSimple: ImageVector? = null
