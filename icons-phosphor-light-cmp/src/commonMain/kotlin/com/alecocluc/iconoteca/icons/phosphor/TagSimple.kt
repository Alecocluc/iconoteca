package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TagSimple: ImageVector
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
                moveTo(245f, 124.67f)
                lineTo(199.37f, 56.23f)
                arcTo(14f, 14f, 0f, false, false, 187.72f, 50f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(187.72f)
                arcToRelative(14f, 14f, 0f, false, false, 11.65f, -6.23f)
                lineTo(245f, 131.33f)
                arcTo(6f, 6f, 0f, false, false, 245f, 124.67f)
                close()
                moveToRelative(-55.61f, 68.44f)
                arcToRelative(2f, 2f, 0f, false, true, -1.66f, 0.89f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(187.72f)
                arcToRelative(2f, 2f, 0f, false, true, 1.66f, 0.89f)
                lineTo(232.79f, 128f)
                close()
            }
        }.build()
        return _TagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TagSimple: ImageVector? = null
