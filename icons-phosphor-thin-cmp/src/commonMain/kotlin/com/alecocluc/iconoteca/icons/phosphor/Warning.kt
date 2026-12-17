package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Warning: ImageVector
    get() {
        if (_Warning != null) {
            return _Warning!!
        }
        _Warning = ImageVector.Builder(
            name = "Warning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.34f, 190.09f)
                lineTo(145.88f, 38.22f)
                horizontalLineToRelative(0f)
                arcToRelative(20.75f, 20.75f, 0f, false, false, -35.76f, 0f)
                lineTo(22.66f, 190.09f)
                arcToRelative(19.52f, 19.52f, 0f, false, false, 0f, 19.71f)
                arcTo(20.36f, 20.36f, 0f, false, false, 40.54f, 220f)
                horizontalLineTo(215.46f)
                arcToRelative(20.36f, 20.36f, 0f, false, false, 17.86f, -10.2f)
                arcTo(19.52f, 19.52f, 0f, false, false, 233.34f, 190.09f)
                close()
                moveTo(226.4f, 205.8f)
                arcToRelative(12.47f, 12.47f, 0f, false, true, -10.94f, 6.2f)
                horizontalLineTo(40.54f)
                arcToRelative(12.47f, 12.47f, 0f, false, true, -10.94f, -6.2f)
                arcToRelative(11.45f, 11.45f, 0f, false, true, 0f, -11.72f)
                lineTo(117.05f, 42.21f)
                arcToRelative(12.76f, 12.76f, 0f, false, true, 21.9f, 0f)
                lineTo(226.4f, 194.08f)
                arcTo(11.45f, 11.45f, 0f, false, true, 226.4f, 205.8f)
                close()
                moveTo(124f, 144f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(12f, 36f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 136f, 180f)
                close()
            }
        }.build()
        return _Warning!!
    }

@Suppress("ObjectPropertyName")
private var _Warning: ImageVector? = null
