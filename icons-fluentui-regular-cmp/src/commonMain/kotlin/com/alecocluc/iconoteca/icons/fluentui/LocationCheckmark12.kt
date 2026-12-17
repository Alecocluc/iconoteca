package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationCheckmark12: ImageVector
    get() {
        if (_LocationCheckmark12 != null) {
            return _LocationCheckmark12!!
        }
        _LocationCheckmark12 = ImageVector.Builder(
            name = "LocationCheckmark12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.35f, 3.4f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(5.5f, 5.54f)
                lineTo(7.65f, 3.4f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(10.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                curveToRelative(0f, 1.86f, 1.42f, 3.81f, 4.2f, 5.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, 0f)
                curveToRelative(2.78f, -2.09f, 4.2f, -4.04f, 4.2f, -5.9f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                curveToRelative(0f, 1.36f, -1.06f, 2.92f, -3.22f, 4.65f)
                lineTo(6f, 9.87f)
                lineToRelative(-0.28f, -0.22f)
                curveTo(3.56f, 7.92f, 2.5f, 6.35f, 2.5f, 5f)
                close()
            }
        }.build()
        return _LocationCheckmark12!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCheckmark12: ImageVector? = null
