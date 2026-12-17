package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NoCell: ImageVector
    get() {
        if (_NoCell != null) {
            return _NoCell!!
        }
        _NoCell = ImageVector.Builder(
            name = "NoCell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.19f, 21.19f)
                lineTo(2.81f, 2.81f)
                lineTo(1.39f, 4.22f)
                lineTo(5f, 7.83f)
                verticalLineTo(23f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-1.17f)
                lineToRelative(0.78f, 0.78f)
                lineToRelative(1.41f, -1.42f)
                close()
                moveTo(7f, 18f)
                verticalLineTo(9.83f)
                lineTo(15.17f, 18f)
                horizontalLineTo(7f)
                close()
                moveTo(8.83f, 6f)
                lineTo(5f, 2.17f)
                verticalLineTo(1f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(15.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                close()
            }
        }.build()
        return _NoCell!!
    }

@Suppress("ObjectPropertyName")
private var _NoCell: ImageVector? = null
