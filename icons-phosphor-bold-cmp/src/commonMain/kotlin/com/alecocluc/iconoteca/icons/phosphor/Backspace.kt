package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Backspace: ImageVector
    get() {
        if (_Backspace != null) {
            return _Backspace!!
        }
        _Backspace = ImageVector.Builder(
            name = "Backspace",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(68.53f)
                arcToRelative(20.09f, 20.09f, 0f, false, false, -17.15f, 9.71f)
                lineTo(5.71f, 121.83f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 12.34f)
                lineToRelative(45.67f, 76.12f)
                arcTo(20.09f, 20.09f, 0f, false, false, 68.53f, 220f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveToRelative(-4f, 160f)
                horizontalLineTo(70.8f)
                lineTo(30f, 128f)
                lineTo(70.8f, 60f)
                horizontalLineTo(212f)
                close()
                moveTo(103.51f, 143.51f)
                lineTo(119f, 128f)
                lineToRelative(-15.52f, -15.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(136f, 111f)
                lineToRelative(15.51f, -15.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(153f, 128f)
                lineToRelative(15.52f, 15.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(136f, 145f)
                lineToRelative(-15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                close()
            }
        }.build()
        return _Backspace!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace: ImageVector? = null
