package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Envelope: ImageVector
    get() {
        if (_Envelope != null) {
            return _Envelope!!
        }
        _Envelope = ImageVector.Builder(
            name = "Envelope",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 224f, 50f)
                close()
                moveToRelative(-96f, 85.86f)
                lineTo(47.42f, 62f)
                horizontalLineTo(208.58f)
                close()
                moveTo(101.67f, 128f)
                lineTo(38f, 186.36f)
                verticalLineTo(69.64f)
                close()
                moveToRelative(8.88f, 8.14f)
                lineTo(124f, 148.42f)
                arcToRelative(6f, 6f, 0f, false, false, 8.1f, 0f)
                lineToRelative(13.4f, -12.28f)
                lineTo(208.58f, 194f)
                horizontalLineTo(47.43f)
                close()
                moveTo(154.33f, 128f)
                lineTo(218f, 69.64f)
                verticalLineTo(186.36f)
                close()
            }
        }.build()
        return _Envelope!!
    }

@Suppress("ObjectPropertyName")
private var _Envelope: ImageVector? = null
