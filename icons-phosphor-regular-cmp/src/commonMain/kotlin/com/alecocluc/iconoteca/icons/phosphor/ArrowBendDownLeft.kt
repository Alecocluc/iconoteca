package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowBendDownLeft: ImageVector
    get() {
        if (_ArrowBendDownLeft != null) {
            return _ArrowBendDownLeft!!
        }
        _ArrowBendDownLeft = ImageVector.Builder(
            name = "ArrowBendDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 56f)
                arcTo(104.11f, 104.11f, 0f, false, true, 128f, 160f)
                horizontalLineTo(51.31f)
                lineToRelative(34.35f, 34.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(51.31f, 144f)
                horizontalLineTo(128f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, -88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowBendDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowBendDownLeft: ImageVector? = null
