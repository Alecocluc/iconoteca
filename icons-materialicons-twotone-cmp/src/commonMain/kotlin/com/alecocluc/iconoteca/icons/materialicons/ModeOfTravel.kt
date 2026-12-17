package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ModeOfTravel: ImageVector
    get() {
        if (_ModeOfTravel != null) {
            return _ModeOfTravel!!
        }
        _ModeOfTravel = ImageVector.Builder(
            name = "ModeOfTravel",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.31f, 18.9f)
                curveToRelative(-0.96f, 1f, -2.06f, 2.03f, -3.31f, 3.1f)
                curveToRelative(-5.33f, -4.55f, -8f, -8.48f, -8f, -11.8f)
                curveTo(4f, 5.22f, 7.8f, 2f, 12f, 2f)
                curveToRelative(4f, 0f, 7.64f, 2.92f, 7.97f, 7.5f)
                horizontalLineToRelative(3.53f)
                lineTo(19f, 14f)
                lineToRelative(-4.5f, -4.5f)
                horizontalLineToRelative(3.47f)
                curveTo(17.65f, 6.24f, 15.13f, 4f, 12f, 4f)
                curveToRelative(-3.35f, 0f, -6f, 2.57f, -6f, 6.2f)
                curveToRelative(0f, 2.34f, 1.95f, 5.44f, 6f, 9.14f)
                curveToRelative(0.64f, -0.59f, 1.23f, -1.16f, 1.77f, -1.71f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.27f, -1.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                arcToRelative(2.492f, 2.492f, 0f, false, true, -3.19f, 2.39f)
                close()
            }
        }.build()
        return _ModeOfTravel!!
    }

@Suppress("ObjectPropertyName")
private var _ModeOfTravel: ImageVector? = null
