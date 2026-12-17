package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CrosshairSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(8f, 191.63f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(31.63f)
                arcTo(88.13f, 88.13f, 0f, false, true, 40.37f, 136f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(40.37f)
                arcTo(88.13f, 88.13f, 0f, false, true, 120f, 40.37f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40.37f)
                arcTo(88.13f, 88.13f, 0f, false, true, 215.63f, 120f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(31.63f)
                arcTo(88.13f, 88.13f, 0f, false, true, 136f, 215.63f)
                close()
            }
        }.build()
        return _CrosshairSimple!!
    }

@Suppress("ObjectPropertyName")
private var _CrosshairSimple: ImageVector? = null
