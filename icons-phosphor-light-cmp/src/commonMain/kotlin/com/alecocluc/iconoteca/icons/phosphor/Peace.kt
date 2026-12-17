package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Peace: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(90f, 102f)
                arcToRelative(89.44f, 89.44f, 0f, false, true, -13f, 46.58f)
                lineToRelative(-71f, -49.7f)
                verticalLineTo(38.2f)
                arcTo(90.12f, 90.12f, 0f, false, true, 218f, 128f)
                close()
                moveTo(122f, 38.2f)
                verticalLineToRelative(86.68f)
                lineToRelative(-71f, 49.7f)
                arcTo(90f, 90f, 0f, false, true, 122f, 38.2f)
                close()
                moveTo(57.92f, 184.4f)
                lineTo(122f, 139.53f)
                verticalLineTo(217.8f)
                arcTo(89.93f, 89.93f, 0f, false, true, 57.92f, 184.4f)
                close()
                moveTo(134f, 217.8f)
                verticalLineTo(139.53f)
                lineToRelative(64.08f, 44.87f)
                arcTo(89.93f, 89.93f, 0f, false, true, 134f, 217.8f)
                close()
            }
        }.build()
        return _Peace!!
    }

@Suppress("ObjectPropertyName")
private var _Peace: ImageVector? = null
