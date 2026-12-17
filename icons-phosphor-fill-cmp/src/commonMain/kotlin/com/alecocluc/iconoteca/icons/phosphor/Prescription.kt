package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Prescription: ImageVector
    get() {
        if (_Prescription != null) {
            return _Prescription!!
        }
        _Prescription = ImageVector.Builder(
            name = "Prescription",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 120f)
                horizontalLineTo(96f)
                verticalLineTo(72f)
                horizontalLineToRelative(32f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                close()
                moveToRelative(96f, -72f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(189.66f, 186.34f)
                lineTo(175.31f, 172f)
                lineToRelative(14.35f, -14.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(164f, 160.69f)
                lineToRelative(-26f, -26f)
                arcTo(40f, 40f, 0f, false, false, 128f, 56f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(20.69f)
                lineToRelative(36f, 36f)
                lineToRelative(-14.35f, 14.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(164f, 183.31f)
                lineToRelative(14.34f, 14.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
            }
        }.build()
        return _Prescription!!
    }

@Suppress("ObjectPropertyName")
private var _Prescription: ImageVector? = null
