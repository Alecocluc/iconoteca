package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TagSimple: ImageVector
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
                moveTo(243.33f, 125.78f)
                lineTo(197.7f, 57.34f)
                arcToRelative(12f, 12f, 0f, false, false, -10f, -5.34f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 64f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(187.72f)
                arcToRelative(12f, 12f, 0f, false, false, 10f, -5.34f)
                lineToRelative(45.63f, -68.44f)
                arcTo(4f, 4f, 0f, false, false, 243.33f, 125.78f)
                close()
                moveToRelative(-52.28f, 68.44f)
                arcToRelative(4f, 4f, 0f, false, true, -3.33f, 1.78f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(187.72f)
                arcToRelative(4f, 4f, 0f, false, true, 3.33f, 1.78f)
                lineTo(235.19f, 128f)
                close()
            }
        }.build()
        return _TagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TagSimple: ImageVector? = null
