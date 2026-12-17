package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TagSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                lineToRelative(-45.62f, 68.44f)
                arcToRelative(8f, 8f, 0f, false, true, -6.66f, 3.56f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(187.72f)
                arcToRelative(8f, 8f, 0f, false, true, 6.66f, 3.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246.66f, 123.56f)
                lineTo(201f, 55.13f)
                arcTo(15.94f, 15.94f, 0f, false, false, 187.72f, 48f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(187.72f)
                arcTo(16f, 16f, 0f, false, false, 201f, 200.88f)
                lineToRelative(45.63f, -68.44f)
                arcTo(8f, 8f, 0f, false, false, 246.66f, 123.56f)
                close()
                moveTo(187.72f, 192f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                horizontalLineTo(187.72f)
                lineToRelative(42.66f, 64f)
                close()
            }
        }.build()
        return _TagSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TagSimple: ImageVector? = null
