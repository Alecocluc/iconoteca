package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AirlineSeatFlatAngled: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveToRelative(14f, 16.64f)
                lineToRelative(-4f, -1.45f)
                verticalLineTo(17f)
                horizontalLineToRelative(4f)
                close()
                moveTo(6f, 8.5f)
                curveToRelative(0.15f, 0f, 0.3f, -0.03f, 0.44f, -0.1f)
                curveToRelative(0.49f, -0.24f, 0.7f, -0.84f, 0.46f, -1.34f)
                arcTo(0.982f, 0.982f, 0f, false, false, 6f, 6.5f)
                arcToRelative(0.999f, 0.999f, 0f, false, false, -0.9f, 1.43f)
                curveToRelative(0.2f, 0.42f, 0.59f, 0.57f, 0.9f, 0.57f)
                close()
                moveToRelative(13.16f, 2.52f)
                lineToRelative(-6.69f, -2.41f)
                lineToRelative(-0.7f, 1.91f)
                lineToRelative(8.59f, 3.11f)
                lineToRelative(0.01f, -0.02f)
                curveToRelative(0.19f, -0.51f, 0.17f, -1.05f, -0.06f, -1.53f)
                arcToRelative(2f, 2f, 0f, false, false, -1.15f, -1.06f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveToRelative(8.5f, 3.05f)
                lineToRelative(4f, 1.44f)
                verticalLineTo(17f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1.81f)
                close()
                moveToRelative(9.84f, -6.05f)
                lineToRelative(-8.56f, -3.09f)
                lineToRelative(-2.08f, 5.66f)
                lineToRelative(12.36f, 4.47f)
                lineToRelative(0.69f, -1.89f)
                arcToRelative(4f, 4f, 0f, false, false, -2.41f, -5.15f)
                close()
                moveToRelative(0.53f, 4.46f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-8.59f, -3.11f)
                lineToRelative(0.7f, -1.91f)
                lineToRelative(6.69f, 2.41f)
                curveToRelative(0.52f, 0.19f, 0.93f, 0.56f, 1.15f, 1.05f)
                curveToRelative(0.23f, 0.49f, 0.25f, 1.04f, 0.06f, 1.54f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(3.01f, 3.01f, 0f, false, false, 2.71f, -4.3f)
                arcTo(3.013f, 3.013f, 0f, false, false, 6f, 4.5f)
                curveToRelative(-0.44f, 0f, -0.88f, 0.1f, -1.3f, 0.3f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -1.4f, 4f)
                curveToRelative(0.51f, 1.07f, 1.58f, 1.7f, 2.7f, 1.7f)
                close()
                moveToRelative(-0.94f, -3.34f)
                curveToRelative(0.05f, -0.14f, 0.18f, -0.4f, 0.51f, -0.56f)
                arcToRelative(0.992f, 0.992f, 0f, false, true, 1.33f, 0.46f)
                curveToRelative(0.24f, 0.5f, 0.02f, 1.1f, -0.47f, 1.34f)
                arcToRelative(0.979f, 0.979f, 0f, false, true, -1.32f, -0.46f)
                arcToRelative(0.986f, 0.986f, 0f, false, true, -0.05f, -0.78f)
                close()
            }
        }.build()
        return _AirlineSeatFlatAngled!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineSeatFlatAngled: ImageVector? = null
