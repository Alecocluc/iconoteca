package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AirplaneLanding16: ImageVector
    get() {
        if (_AirplaneLanding16 != null) {
            return _AirplaneLanding16!!
        }
        _AirplaneLanding16 = ImageVector.Builder(
            name = "AirplaneLanding16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.85f, 2.85f)
                lineToRelative(1.07f, 2.19f)
                horizontalLineTo(8.89f)
                lineTo(6f, 4f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -1.6f, 2.15f, -2.08f, 2.85f, -0.65f)
                close()
                moveToRelative(3.12f, 3.17f)
                arcToRelative(3f, 3f, 0f, false, true, 3.03f, 3f)
                verticalLineToRelative(0.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.98f, 1.42f)
                lineToRelative(-2.25f, -0.77f)
                lineToRelative(-5.23f, 1.77f)
                curveToRelative(-1.54f, 0.51f, -2.69f, -1.43f, -1.5f, -2.53f)
                lineToRelative(1.22f, -1.12f)
                lineToRelative(-3.24f, -1.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.73f, -2.3f)
                lineTo(3f, 2.47f)
                curveToRelative(0.63f, -0.88f, 2f, -0.44f, 2f, 0.63f)
                verticalLineToRelative(1.6f)
                lineToRelative(3.54f, 1.29f)
                arcToRelative(1f, 1f, 0f, false, false, 0.36f, 0.06f)
                lineToRelative(3.07f, -0.03f)
                close()
                moveTo(1f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _AirplaneLanding16!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding16: ImageVector? = null
