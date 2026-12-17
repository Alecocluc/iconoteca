package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AirplaneLanding20: ImageVector
    get() {
        if (_AirplaneLanding20 != null) {
            return _AirplaneLanding20!!
        }
        _AirplaneLanding20 = ImageVector.Builder(
            name = "AirplaneLanding20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.88f, 6f)
                lineToRelative(-1.03f, -2.15f)
                curveTo(10.16f, 2.41f, 8f, 2.91f, 8f, 4.5f)
                verticalLineToRelative(0.74f)
                lineToRelative(2.77f, 0.76f)
                horizontalLineToRelative(1.11f)
                close()
                moveToRelative(-1.11f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.27f, -0.04f)
                lineTo(6f, 5.74f)
                verticalLineTo(4.2f)
                curveToRelative(0f, -1.22f, -1.61f, -1.66f, -2.23f, -0.6f)
                lineTo(2.24f, 6.19f)
                curveToRelative(-0.57f, 0.96f, -0.1f, 2.2f, 0.96f, 2.55f)
                lineToRelative(3.42f, 1.12f)
                lineToRelative(-1.68f, 1.52f)
                curveToRelative(-1.17f, 1.08f, -0.08f, 3f, 1.45f, 2.55f)
                lineToRelative(6.6f, -1.99f)
                lineToRelative(3.04f, 1f)
                arcTo(1.5f, 1.5f, 0f, false, false, 18f, 11.5f)
                verticalLineTo(11f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineToRelative(-3.23f)
                close()
                moveTo(2f, 17.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _AirplaneLanding20!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding20: ImageVector? = null
