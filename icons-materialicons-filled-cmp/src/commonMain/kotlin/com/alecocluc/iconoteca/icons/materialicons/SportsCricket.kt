package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SportsCricket: ImageVector
    get() {
        if (_SportsCricket != null) {
            return _SportsCricket!!
        }
        _SportsCricket = ImageVector.Builder(
            name = "SportsCricket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.05f, 12.81f)
                lineTo(6.56f, 4.32f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(2.32f, 7.15f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(8.49f, 8.49f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
                moveToRelative(-0.709f, 4.946f)
                lineToRelative(1.414f, -1.414f)
                lineToRelative(4.243f, 4.243f)
                lineToRelative(-1.414f, 1.414f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -7f, 0f)
                close()
            }
        }.build()
        return _SportsCricket!!
    }

@Suppress("ObjectPropertyName")
private var _SportsCricket: ImageVector? = null
