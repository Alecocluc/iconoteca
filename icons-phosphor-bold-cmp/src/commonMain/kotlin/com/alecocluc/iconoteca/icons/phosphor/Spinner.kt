package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Spinner: ImageVector
    get() {
        if (_Spinner != null) {
            return _Spinner!!
        }
        _Spinner = ImageVector.Builder(
            name = "Spinner",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 32f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(33.25f, 62.75f)
                arcToRelative(12f, 12f, 0f, false, false, 8.49f, -3.52f)
                lineTo(204.37f, 68.6f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(164.77f, 74.26f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, 20.49f)
                close()
                moveTo(224f, 116f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-42.26f, 48.77f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineToRelative(22.63f, 22.63f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(128f, 180f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(192f)
                arcTo(12f, 12f, 0f, false, false, 128f, 180f)
                close()
                moveTo(74.26f, 164.77f)
                lineTo(51.63f, 187.4f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(22.63f, -22.63f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                close()
                moveTo(76f, 128f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 76f, 128f)
                close()
                moveTo(68.6f, 51.63f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(74.26f, 91.23f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _Spinner!!
    }

@Suppress("ObjectPropertyName")
private var _Spinner: ImageVector? = null
