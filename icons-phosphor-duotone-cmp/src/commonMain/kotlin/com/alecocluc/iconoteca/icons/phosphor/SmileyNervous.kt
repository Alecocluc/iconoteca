package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SmileyNervous: ImageVector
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
                moveToRelative(53.66f, -53.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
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
                close()
                moveTo(80f, 108f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 80f, 108f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 152f, 108f)
                close()
            }
        }.build()
        return _SmileyNervous!!
    }

@Suppress("ObjectPropertyName")
private var _SmileyNervous: ImageVector? = null
