package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SpaceShuttle: ImageVector
    get() {
        if (_SpaceShuttle != null) {
            return _SpaceShuttle!!
        }
        _SpaceShuttle = ImageVector.Builder(
            name = "SpaceShuttle",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 368f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(50f, 0f)
                curveToRelative(40.6f, 0f, 80.4f, -11f, 115.2f, -31.9f)
                lineToRelative(133.5f, -80.1f)
                lineToRelative(-93.3f, 0f)
                lineToRelative(-64.9f, 38.9f)
                curveToRelative(-14f, 8.4f, -28.9f, 14.7f, -44.5f, 19f)
                lineToRelative(0f, -66.4f)
                curveToRelative(9.7f, -5.6f, 17.8f, -13.7f, 23.4f, -23.4f)
                lineToRelative(198.8f, 0f)
                curveToRelative(67.1f, 0f, 127.8f, -20.6f, 170.3f, -70.6f)
                curveToRelative(4.6f, -5.4f, 4.6f, -13.3f, 0f, -18.8f)
                curveToRelative(-42.5f, -50.1f, -103.2f, -70.6f, -170.3f, -70.6f)
                lineToRelative(-198.8f, 0f)
                curveToRelative(-5.6f, -9.7f, -13.7f, -17.8f, -23.4f, -23.4f)
                lineToRelative(0f, -66.4f)
                curveToRelative(15.6f, 4.2f, 30.6f, 10.6f, 44.5f, 19f)
                lineToRelative(64.9f, 38.9f)
                lineToRelative(93.3f, 0f)
                lineToRelative(-133.5f, -80.1f)
                curveTo(178.4f, 43f, 138.6f, 32f, 98f, 32f)
                lineTo(48f, 32f)
                curveTo(21.5f, 32f, 0f, 53.5f, 0f, 80f)
                lineTo(0f, 368f)
                close()
                moveToRelative(96f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(48f, 0f)
                close()
                moveTo(96f, 80f)
                lineToRelative(0f, 64f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(48f, 0f)
                close()
                moveTo(416f, 224f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                reflectiveCurveToRelative(-16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                close()
            }
        }.build()
        return _SpaceShuttle!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceShuttle: ImageVector? = null
