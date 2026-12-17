package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SquareBinary: ImageVector
    get() {
        if (_SquareBinary != null) {
            return _SquareBinary!!
        }
        _SquareBinary = ImageVector.Builder(
            name = "SquareBinary",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 320f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                close()
                moveToRelative(144f, 4f)
                curveToRelative(-24.3f, 0f, -44f, 19.7f, -44f, 44f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 24.3f, 19.7f, 44f, 44f, 44f)
                lineToRelative(32f, 0f)
                curveToRelative(24.3f, 0f, 44f, -19.7f, 44f, -44f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -24.3f, -19.7f, -44f, -44f, -44f)
                lineToRelative(-32f, 0f)
                close()
                moveToRelative(-4f, 44f)
                curveToRelative(0f, -2.2f, 1.8f, -4f, 4f, -4f)
                lineToRelative(32f, 0f)
                curveToRelative(2.2f, 0f, 4f, 1.8f, 4f, 4f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 2.2f, -1.8f, 4f, -4f, 4f)
                lineToRelative(-32f, 0f)
                curveToRelative(-2.2f, 0f, -4f, -1.8f, -4f, -4f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(140f, -44f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                curveToRelative(0f, 9.7f, 6.9f, 17.7f, 16f, 19.6f)
                lineToRelative(0f, 76.4f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -11f, -9f, -20f, -20f, -20f)
                lineToRelative(-16f, 0f)
                close()
                moveTo(132f, 296f)
                curveToRelative(0f, 9.7f, 6.9f, 17.7f, 16f, 19.6f)
                lineToRelative(0f, 76.4f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -11f, -9f, -20f, -20f, -20f)
                lineToRelative(-16f, 0f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                close()
                moveToRelative(96f, 24f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 24.3f, 19.7f, 44f, 44f, 44f)
                lineToRelative(32f, 0f)
                curveToRelative(24.3f, 0f, 44f, -19.7f, 44f, -44f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -24.3f, -19.7f, -44f, -44f, -44f)
                lineToRelative(-32f, 0f)
                curveToRelative(-24.3f, 0f, -44f, 19.7f, -44f, 44f)
                close()
                moveToRelative(44f, -4f)
                lineToRelative(32f, 0f)
                curveToRelative(2.2f, 0f, 4f, 1.8f, 4f, 4f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 2.2f, -1.8f, 4f, -4f, 4f)
                lineToRelative(-32f, 0f)
                curveToRelative(-2.2f, 0f, -4f, -1.8f, -4f, -4f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -2.2f, 1.8f, -4f, 4f, -4f)
                close()
            }
        }.build()
        return _SquareBinary!!
    }

@Suppress("ObjectPropertyName")
private var _SquareBinary: ImageVector? = null
