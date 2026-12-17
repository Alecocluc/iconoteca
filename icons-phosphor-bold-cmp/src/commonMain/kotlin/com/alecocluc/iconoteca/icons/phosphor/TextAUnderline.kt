package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextAUnderline: ImageVector
    get() {
        if (_TextAUnderline != null) {
            return _TextAUnderline!!
        }
        _TextAUnderline = ImageVector.Builder(
            name = "TextAUnderline",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(58.89f, 178.86f)
                arcToRelative(12f, 12f, 0f, false, false, 16f, -5.75f)
                lineTo(90.44f, 140f)
                horizontalLineToRelative(75.12f)
                lineToRelative(15.58f, 33.11f)
                arcToRelative(12f, 12f, 0f, false, false, 21.72f, -10.22f)
                lineToRelative(-64f, -136f)
                arcToRelative(12f, 12f, 0f, false, false, -21.72f, 0f)
                lineToRelative(-64f, 136f)
                arcTo(12f, 12f, 0f, false, false, 58.89f, 178.86f)
                close()
                moveTo(128f, 60.18f)
                lineTo(154.27f, 116f)
                horizontalLineTo(101.73f)
                close()
                moveTo(228f, 216f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 216f)
                close()
            }
        }.build()
        return _TextAUnderline!!
    }

@Suppress("ObjectPropertyName")
private var _TextAUnderline: ImageVector? = null
