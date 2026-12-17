package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Envelope: ImageVector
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
                moveTo(224f, 52f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 224f, 52f)
                close()
                moveToRelative(-96f, 86.57f)
                lineTo(42.28f, 60f)
                horizontalLineTo(213.72f)
                close()
                moveTo(104.63f, 128f)
                lineTo(36f, 190.91f)
                verticalLineTo(65.09f)
                close()
                moveToRelative(5.92f, 5.43f)
                lineTo(125.3f, 147f)
                arcToRelative(4f, 4f, 0f, false, false, 5.4f, 0f)
                lineToRelative(14.75f, -13.52f)
                lineTo(213.72f, 196f)
                horizontalLineTo(42.28f)
                close()
                moveTo(151.37f, 128f)
                lineTo(220f, 65.09f)
                verticalLineTo(190.91f)
                close()
            }
        }.build()
        return _Envelope!!
    }

@Suppress("ObjectPropertyName")
private var _Envelope: ImageVector? = null
