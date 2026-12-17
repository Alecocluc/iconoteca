package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretUpDown: ImageVector
    get() {
        if (_CaretUpDown != null) {
            return _CaretUpDown!!
        }
        _CaretUpDown = ImageVector.Builder(
            name = "CaretUpDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.83f, 173.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(128f, 218.34f)
                lineToRelative(45.17f, -45.17f)
                arcTo(4f, 4f, 0f, false, true, 178.83f, 173.17f)
                close()
                moveToRelative(-96f, -90.34f)
                lineTo(128f, 37.66f)
                lineToRelative(45.17f, 45.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _CaretUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUpDown: ImageVector? = null
