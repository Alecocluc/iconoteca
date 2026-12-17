package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.XCircle: ImageVector
    get() {
        if (_XCircle != null) {
            return _XCircle!!
        }
        _XCircle = ImageVector.Builder(
            name = "XCircle",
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
                moveTo(165.66f, 101.66f)
                lineTo(139.31f, 128f)
                lineToRelative(26.35f, 26.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(128f, 139.31f)
                lineToRelative(-26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(116.69f, 128f)
                lineTo(90.34f, 101.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 116.69f)
                lineToRelative(26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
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
        return _XCircle!!
    }

@Suppress("ObjectPropertyName")
private var _XCircle: ImageVector? = null
