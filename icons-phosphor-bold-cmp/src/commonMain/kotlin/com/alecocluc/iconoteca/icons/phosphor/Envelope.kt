package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Envelope: ImageVector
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
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 56f)
                verticalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 224f, 44f)
                close()
                moveToRelative(-96f, 83.72f)
                lineTo(62.85f, 68f)
                horizontalLineToRelative(130.3f)
                close()
                moveTo(92.79f, 128f)
                lineTo(44f, 172.72f)
                verticalLineTo(83.28f)
                close()
                moveToRelative(17.76f, 16.28f)
                lineToRelative(9.34f, 8.57f)
                arcToRelative(12f, 12f, 0f, false, false, 16.22f, 0f)
                lineToRelative(9.34f, -8.57f)
                lineTo(193.15f, 188f)
                horizontalLineTo(62.85f)
                close()
                moveTo(163.21f, 128f)
                lineTo(212f, 83.28f)
                verticalLineToRelative(89.44f)
                close()
            }
        }.build()
        return _Envelope!!
    }

@Suppress("ObjectPropertyName")
private var _Envelope: ImageVector? = null
