package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.AirlineSeatFlatAngled: ImageVector
    get() {
        if (_AirlineSeatFlatAngled != null) {
            return _AirlineSeatFlatAngled!!
        }
        _AirlineSeatFlatAngled = ImageVector.Builder(
            name = "AirlineSeatFlatAngled",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.25f, 14.29f)
                lineToRelative(-0.69f, 1.89f)
                lineTo(9.2f, 11.71f)
                lineToRelative(2.08f, -5.66f)
                lineToRelative(8.56f, 3.09f)
                arcToRelative(4f, 4f, 0f, false, true, 2.41f, 5.15f)
                close()
                moveTo(1.5f, 12.14f)
                lineTo(8f, 14.48f)
                verticalLineTo(19f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-1.63f)
                lineTo(20.52f, 19f)
                lineToRelative(0.69f, -1.89f)
                lineToRelative(-19.02f, -6.86f)
                lineToRelative(-0.69f, 1.89f)
                close()
                moveToRelative(5.8f, -1.94f)
                arcToRelative(3.01f, 3.01f, 0f, false, false, 1.41f, -4f)
                arcTo(3.005f, 3.005f, 0f, false, false, 4.7f, 4.8f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -1.4f, 4f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 4f, 1.4f)
                close()
            }
        }.build()
        return _AirlineSeatFlatAngled!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlatAngled: ImageVector? = null
