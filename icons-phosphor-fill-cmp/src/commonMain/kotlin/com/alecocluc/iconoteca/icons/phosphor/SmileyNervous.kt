package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SmileyNervous: ImageVector
    get() {
        if (_SmileyNervous != null) {
            return _SmileyNervous!!
        }
        _SmileyNervous = ImageVector.Builder(
            name = "SmileyNervous",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(36f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 164f, 96f)
                close()
                moveTo(92f, 96f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 92f, 96f)
                close()
                moveToRelative(89.66f, 77.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(160f, 163.31f)
                lineToRelative(-10.34f, 10.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(128f, 163.31f)
                lineToRelative(-10.34f, 10.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(96f, 163.31f)
                lineTo(85.66f, 173.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(112f, 156.69f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(144f, 156.69f)
                lineToRelative(10.34f, -10.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(16f, 16f)
                arcTo(8f, 8f, 0f, false, true, 181.66f, 173.66f)
                close()
            }
        }.build()
        return _SmileyNervous!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyNervous: ImageVector? = null
