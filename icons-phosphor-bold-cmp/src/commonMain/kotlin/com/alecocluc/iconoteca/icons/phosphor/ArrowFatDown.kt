package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatDown: ImageVector
    get() {
        if (_ArrowFatDown != null) {
            return _ArrowFatDown!!
        }
        _ArrowFatDown = ImageVector.Builder(
            name = "ArrowFatDown",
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
                verticalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 68f, 48f)
                verticalLineToRelative(76f)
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
                verticalLineTo(52f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(19f)
                close()
            }
        }.build()
        return _ArrowFatDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatDown: ImageVector? = null
