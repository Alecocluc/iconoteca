package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeGarage24: ImageVector
    get() {
        if (_HomeGarage24 != null) {
            return _HomeGarage24!!
        }
        _HomeGarage24 = ImageVector.Builder(
            name = "HomeGarage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.46f, 2.53f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -2.92f, 0f)
                lineTo(3.8f, 8.26f)
                curveTo(3.3f, 8.7f, 3f, 9.32f, 3f, 9.98f)
                verticalLineToRelative(9.27f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(6.5f)
                verticalLineToRelative(-6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(21f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9.98f)
                curveToRelative(0f, -0.66f, -0.3f, -1.3f, -0.8f, -1.72f)
                lineToRelative(-6.74f, -5.73f)
                close()
                moveTo(16f, 21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(8f)
                verticalLineTo(21f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineTo(8f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(17f)
                close()
            }
        }.build()
        return _HomeGarage24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeGarage24: ImageVector? = null
