package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Peace: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(84f, 108f)
                arcToRelative(83.43f, 83.43f, 0f, false, true, -9f, 37.84f)
                lineToRelative(-63f, -44.09f)
                verticalLineTo(44.87f)
                arcTo(84.12f, 84.12f, 0f, false, true, 212f, 128f)
                close()
                moveTo(116f, 44.87f)
                verticalLineToRelative(76.88f)
                lineTo(53f, 165.84f)
                arcToRelative(83.93f, 83.93f, 0f, false, true, 63f, -121f)
                close()
                moveTo(66.83f, 185.48f)
                lineTo(116f, 151.05f)
                verticalLineToRelative(60.08f)
                arcTo(83.86f, 83.86f, 0f, false, true, 66.83f, 185.48f)
                close()
                moveTo(140f, 211.13f)
                verticalLineTo(151.05f)
                lineToRelative(49.17f, 34.43f)
                arcTo(83.86f, 83.86f, 0f, false, true, 140f, 211.13f)
                close()
            }
        }.build()
        return _Peace!!
    }

@Suppress("ObjectPropertyName")
private var _Peace: ImageVector? = null
