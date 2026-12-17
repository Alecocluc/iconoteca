package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.LinkSimple: ImageVector
    get() {
        if (_LinkSimple != null) {
            return _LinkSimple!!
        }
        _LinkSimple = ImageVector.Builder(
            name = "LinkSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(144.56f, 173.66f)
                lineToRelative(-21.45f, 21.45f)
                arcToRelative(44f, 44f, 0f, false, true, -62.22f, -62.22f)
                lineToRelative(21.45f, -21.46f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.31f)
                lineTo(72.2f, 144.2f)
                arcToRelative(28f, 28f, 0f, false, false, 39.6f, 39.6f)
                lineToRelative(21.45f, -21.46f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 11.32f)
                close()
                moveToRelative(-34.9f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveToRelative(85.45f, -34.55f)
                lineToRelative(-21.45f, 21.45f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.31f)
                lineTo(183.8f, 111.8f)
                arcToRelative(28f, 28f, 0f, false, false, -39.6f, -39.6f)
                lineTo(122.74f, 93.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.32f)
                lineToRelative(21.46f, -21.45f)
                arcToRelative(44f, 44f, 0f, false, true, 62.22f, 62.22f)
                close()
            }
        }.build()
        return _LinkSimple!!
    }

@Suppress("ObjectPropertyName")
private var _LinkSimple: ImageVector? = null
