package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CrosshairSimple: ImageVector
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
                moveTo(176f, 136f)
                horizontalLineToRelative(23.54f)
                arcTo(72.11f, 72.11f, 0f, false, true, 136f, 199.54f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(23.54f)
                arcTo(72.11f, 72.11f, 0f, false, true, 56.46f, 136f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(56.46f)
                arcTo(72.11f, 72.11f, 0f, false, true, 120f, 56.46f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(56.46f)
                arcTo(72.11f, 72.11f, 0f, false, true, 199.54f, 120f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(56f, -8f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _CrosshairSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CrosshairSimple: ImageVector? = null
