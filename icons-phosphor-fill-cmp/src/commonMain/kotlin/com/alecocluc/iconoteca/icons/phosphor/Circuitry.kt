package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Circuitry: ImageVector
    get() {
        if (_Circuitry != null) {
            return _Circuitry!!
        }
        _Circuitry = ImageVector.Builder(
            name = "Circuitry",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 111.31f)
                lineToRelative(48f, 48f)
                verticalLineTo(220f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(68f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(153.38f)
                arcToRelative(24f, 24f, 0f, true, false, 16f, 0f)
                close()
                moveTo(80f, 184f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 80f, 184f)
                close()
                moveToRelative(104f, -80f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 184f, 104f)
                close()
                moveToRelative(24f, -72f)
                horizontalLineTo(156f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(68.69f)
                lineToRelative(13.66f, 13.66f)
                arcToRelative(24f, 24f, 0f, true, true, -11.31f, 11.31f)
                lineToRelative(-16f, -16f)
                arcTo(8f, 8f, 0f, false, true, 136f, 72f)
                verticalLineTo(36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(92f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(88.69f)
                lineToRelative(61.66f, 61.65f)
                arcTo(8f, 8f, 0f, false, true, 152f, 156f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
            }
        }.build()
        return _Circuitry!!
    }

@Suppress("ObjectPropertyName")
private var _Circuitry: ImageVector? = null
