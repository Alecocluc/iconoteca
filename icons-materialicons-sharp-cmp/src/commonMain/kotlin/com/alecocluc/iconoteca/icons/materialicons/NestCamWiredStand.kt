package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.NestCamWiredStand: ImageVector
    get() {
        if (_NestCamWiredStand != null) {
            return _NestCamWiredStand!!
        }
        _NestCamWiredStand = ImageVector.Builder(
            name = "NestCamWiredStand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(18f, 0.85f)
                lineToRelative(-6.02f, 0.55f)
                curveTo(8.95f, 1.7f, 6.37f, 4f, 6.04f, 7.03f)
                arcToRelative(6.362f, 6.362f, 0f, false, false, 5.68f, 7.04f)
                lineToRelative(1.9f, 0.19f)
                lineToRelative(-0.56f, 0.85f)
                curveToRelative(-0.88f, -0.19f, -1.83f, -0.18f, -2.85f, 0.25f)
                curveToRelative(-2f, 0.85f, -3.21f, 2.89f, -3.21f, 5.05f)
                verticalLineTo(23f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.67f, -0.83f, -3.15f, -2.09f, -4.06f)
                lineToRelative(0.97f, -1.45f)
                lineToRelative(2.12f, 0.23f)
                verticalLineTo(0.85f)
                close()
            }
        }.build()
        return _NestCamWiredStand!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamWiredStand: ImageVector? = null
