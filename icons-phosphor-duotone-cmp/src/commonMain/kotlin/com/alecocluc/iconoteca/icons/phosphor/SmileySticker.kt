package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SmileySticker: ImageVector
    get() {
        if (_SmileySticker != null) {
            return _SmileySticker!!
        }
        _SmileySticker = ImageVector.Builder(
            name = "SmileySticker",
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
                arcToRelative(95.91f, 95.91f, 0f, false, true, -4.21f, 28.21f)
                lineToRelative(-63.57f, 63.58f)
                arcTo(96f, 96f, 0f, true, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174.92f, 156f)
                curveToRelative(-10.29f, 17.79f, -27.39f, 28f, -46.92f, 28f)
                reflectiveCurveToRelative(-36.63f, -10.2f, -46.92f, -28f)
                arcToRelative(8f, 8f, 0f, true, true, 13.84f, -8f)
                curveToRelative(7.47f, 12.91f, 19.21f, 20f, 33.08f, 20f)
                reflectiveCurveToRelative(25.61f, -7.1f, 33.08f, -20f)
                arcToRelative(8f, 8f, 0f, true, true, 13.84f, 8f)
                close()
                moveTo(232f, 128f)
                arcToRelative(104.35f, 104.35f, 0f, false, true, -4.56f, 30.56f)
                arcToRelative(8f, 8f, 0f, false, true, -2f, 3.31f)
                lineToRelative(-63.57f, 63.57f)
                arcToRelative(7.9f, 7.9f, 0f, false, true, -3.3f, 2f)
                arcTo(104f, 104f, 0f, true, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(87.89f, 87.89f, 0f, true, false, -64f, 84.69f)
                lineTo(212.69f, 152f)
                arcTo(88.05f, 88.05f, 0f, false, false, 216f, 128f)
                close()
                moveTo(92f, 120f)
                arcToRelative(12f, 12f, 0f, true, false, -12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 92f, 120f)
                close()
                moveToRelative(72f, -24f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 164f, 96f)
                close()
            }
        }.build()
        return _SmileySticker!!
    }

@Suppress("ObjectPropertyName")
private var _SmileySticker: ImageVector? = null
