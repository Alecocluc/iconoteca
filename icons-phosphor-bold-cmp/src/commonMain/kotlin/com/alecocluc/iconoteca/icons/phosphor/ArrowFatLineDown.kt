package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLineDown: ImageVector
    get() {
        if (_ArrowFatLineDown != null) {
            return _ArrowFatLineDown!!
        }
        _ArrowFatLineDown = ImageVector.Builder(
            name = "ArrowFatLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.09f, 131.41f)
                arcTo(12f, 12f, 0f, false, false, 224f, 124f)
                horizontalLineTo(188f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 68f, 80f)
                verticalLineToRelative(44f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -8.48f, 20.49f)
                lineToRelative(96f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 235.09f, 131.41f)
                close()
                moveTo(128f, 215f)
                lineTo(61f, 148f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(92f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(19f)
                close()
                moveTo(68f, 40f)
                arcTo(12f, 12f, 0f, false, true, 80f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 68f, 40f)
                close()
            }
        }.build()
        return _ArrowFatLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLineDown: ImageVector? = null
