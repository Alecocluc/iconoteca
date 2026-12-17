package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Peace: ImageVector
    get() {
        if (_Peace != null) {
            return _Peace!!
        }
        _Peace = ImageVector.Builder(
            name = "Peace",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 143.37f)
                lineToRelative(46f, 32.2f)
                arcToRelative(71.86f, 71.86f, 0f, false, true, -46f, 24f)
                close()
                moveTo(56f, 128f)
                arcToRelative(71.61f, 71.61f, 0f, false, false, 8.81f, 34.48f)
                lineTo(120f, 123.84f)
                verticalLineTo(56.46f)
                arcTo(72.08f, 72.08f, 0f, false, false, 56f, 128f)
                close()
                moveToRelative(64f, 71.54f)
                verticalLineTo(143.37f)
                lineToRelative(-46f, 32.2f)
                arcTo(71.86f, 71.86f, 0f, false, false, 120f, 199.54f)
                close()
                moveTo(136f, 56.46f)
                verticalLineToRelative(67.38f)
                lineToRelative(55.19f, 38.64f)
                arcTo(72f, 72f, 0f, false, false, 136f, 56.46f)
                close()
                moveTo(232f, 128f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _Peace!!
    }

@Suppress("ObjectPropertyName")
private var _Peace: ImageVector? = null
