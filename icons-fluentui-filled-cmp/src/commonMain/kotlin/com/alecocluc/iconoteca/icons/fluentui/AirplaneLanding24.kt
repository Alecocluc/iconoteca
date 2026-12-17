package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AirplaneLanding24: ImageVector
    get() {
        if (_AirplaneLanding24 != null) {
            return _AirplaneLanding24!!
        }
        _AirplaneLanding24 = ImageVector.Builder(
            name = "AirplaneLanding24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 5.04f)
                verticalLineToRelative(0.78f)
                lineToRelative(3.03f, 1.2f)
                horizontalLineToRelative(2.12f)
                lineToRelative(-1.25f, -2.8f)
                curveTo(13f, 2.2f, 10f, 2.83f, 10f, 5.03f)
                close()
                moveToRelative(2.72f, 2.93f)
                lineTo(8.5f, 6.3f)
                verticalLineTo(4.76f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.21f, -0.96f)
                lineTo(3.38f, 6.7f)
                arcToRelative(2.3f, 2.3f, 0f, false, false, 1.04f, 3.4f)
                lineToRelative(3.5f, 1.46f)
                lineToRelative(-2.05f, 1.9f)
                curveToRelative(-1.62f, 1.5f, 0f, 4.16f, 2.09f, 3.4f)
                lineToRelative(6.76f, -2.46f)
                lineToRelative(3.46f, 1.44f)
                arcTo(2.04f, 2.04f, 0f, false, false, 21f, 13.96f)
                verticalLineToRelative(-1.23f)
                curveToRelative(0f, -2.6f, -2.11f, -4.71f, -4.72f, -4.71f)
                horizontalLineToRelative(-3.32f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, -0.24f, -0.05f)
                close()
                moveTo(3f, 20.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _AirplaneLanding24!!
    }

@Suppress("ObjectPropertyName")
private var _AirplaneLanding24: ImageVector? = null
