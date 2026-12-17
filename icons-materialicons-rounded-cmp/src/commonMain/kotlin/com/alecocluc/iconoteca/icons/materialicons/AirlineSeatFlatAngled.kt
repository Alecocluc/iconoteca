package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AirlineSeatFlatAngled: ImageVector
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
                lineToRelative(1.39f, -3.79f)
                arcToRelative(2.007f, 2.007f, 0f, false, true, 2.56f, -1.19f)
                lineToRelative(6.69f, 2.41f)
                arcToRelative(4f, 4f, 0f, false, true, 2.41f, 5.15f)
                close()
                moveToRelative(-19.8f, -1.81f)
                lineToRelative(5.55f, 2f)
                verticalLineTo(18f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.63f)
                lineToRelative(3.58f, 1.29f)
                curveToRelative(0.52f, 0.19f, 1.1f, -0.08f, 1.29f, -0.6f)
                curveToRelative(0.19f, -0.52f, -0.08f, -1.1f, -0.6f, -1.29f)
                lineTo(3.13f, 10.59f)
                curveToRelative(-0.52f, -0.19f, -1.1f, 0.08f, -1.29f, 0.6f)
                curveToRelative(-0.18f, 0.52f, 0.09f, 1.1f, 0.61f, 1.29f)
                close()
                moveTo(7.3f, 10.2f)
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
