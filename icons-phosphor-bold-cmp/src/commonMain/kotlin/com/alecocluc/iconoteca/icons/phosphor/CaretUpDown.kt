package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretUpDown: ImageVector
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
                moveTo(184.49f, 167.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 207f)
                lineToRelative(39.51f, -39.52f)
                arcTo(12f, 12f, 0f, false, true, 184.49f, 167.51f)
                close()
                moveToRelative(-96f, -79f)
                lineTo(128f, 49f)
                lineToRelative(39.51f, 39.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                close()
            }
        }.build()
        return _CaretUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUpDown: ImageVector? = null
