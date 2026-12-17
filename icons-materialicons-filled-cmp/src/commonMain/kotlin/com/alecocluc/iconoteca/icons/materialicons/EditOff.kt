package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.EditOff: ImageVector
    get() {
        if (_EditOff != null) {
            return _EditOff!!
        }
        _EditOff = ImageVector.Builder(
            name = "EditOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.126f, 8.125f)
                lineToRelative(1.937f, -1.937f)
                lineToRelative(3.747f, 3.747f)
                lineToRelative(-1.937f, 1.938f)
                close()
                moveTo(20.71f, 5.63f)
                lineToRelative(-2.34f, -2.34f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-1.83f, 1.83f)
                lineToRelative(3.75f, 3.75f)
                lineTo(20.71f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.37f)
                close()
                moveTo(2f, 5f)
                lineToRelative(6.63f, 6.63f)
                lineTo(3f, 17.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.75f)
                lineToRelative(5.63f, -5.62f)
                lineTo(18f, 21f)
                lineToRelative(2f, -2f)
                lineTo(4f, 3f)
                lineTo(2f, 5f)
                close()
            }
        }.build()
        return _EditOff!!
    }

@Suppress("ObjectPropertyName")
private var _EditOff: ImageVector? = null
