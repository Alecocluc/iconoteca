package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BagSimple: ImageVector
    get() {
        if (_BagSimple != null) {
            return _BagSimple!!
        }
        _BagSimple = ImageVector.Builder(
            name = "BagSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 60f)
                horizontalLineTo(179.83f)
                arcTo(52f, 52f, 0f, false, false, 76.17f, 60f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 80f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 216f, 60f)
                close()
                moveTo(128f, 36f)
                arcToRelative(28f, 28f, 0f, false, true, 27.71f, 24f)
                horizontalLineTo(100.29f)
                arcTo(28f, 28f, 0f, false, true, 128f, 36f)
                close()
                moveToRelative(84f, 160f)
                horizontalLineTo(44f)
                verticalLineTo(84f)
                horizontalLineTo(212f)
                close()
            }
        }.build()
        return _BagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _BagSimple: ImageVector? = null
