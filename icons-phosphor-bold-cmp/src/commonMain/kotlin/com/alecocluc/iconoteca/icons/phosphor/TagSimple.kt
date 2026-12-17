package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TagSimple: ImageVector
    get() {
        if (_TagSimple != null) {
            return _TagSimple!!
        }
        _TagSimple = ImageVector.Builder(
            name = "TagSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 121.34f)
                lineTo(204.36f, 52.91f)
                arcTo(20f, 20f, 0f, false, false, 187.72f, 44f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 64f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(187.72f)
                arcToRelative(20f, 20f, 0f, false, false, 16.64f, -8.91f)
                lineTo(250f, 134.66f)
                arcTo(12f, 12f, 0f, false, false, 250f, 121.34f)
                close()
                moveTo(185.58f, 188f)
                horizontalLineTo(44f)
                verticalLineTo(68f)
                horizontalLineTo(185.58f)
                lineToRelative(40f, 60f)
                close()
            }
        }.build()
        return _TagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TagSimple: ImageVector? = null
