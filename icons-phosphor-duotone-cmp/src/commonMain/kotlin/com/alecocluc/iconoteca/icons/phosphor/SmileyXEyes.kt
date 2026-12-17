package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SmileyXEyes: ImageVector
    get() {
        if (_SmileyXEyes != null) {
            return _SmileyXEyes!!
        }
        _SmileyXEyes = ImageVector.Builder(
            name = "SmileyXEyes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(61.66f, -93.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(168f, 123.31f)
                lineToRelative(-10.34f, 10.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(156.69f, 112f)
                lineToRelative(-10.35f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(168f, 100.69f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(179.31f, 112f)
                close()
                moveToRelative(-80f, -20.68f)
                lineTo(99.31f, 112f)
                lineToRelative(10.35f, 10.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(88f, 123.31f)
                lineTo(77.66f, 133.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(76.69f, 112f)
                lineTo(66.34f, 101.66f)
                arcTo(8f, 8f, 0f, false, true, 77.66f, 90.34f)
                lineTo(88f, 100.69f)
                lineTo(98.34f, 90.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveTo(140f, 180f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 140f, 180f)
                close()
            }
        }.build()
        return _SmileyXEyes!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyXEyes: ImageVector? = null
