package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeGarage24: ImageVector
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
                moveTo(11.51f, 3.68f)
                lineTo(4.76f, 9.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.26f, 0.57f)
                verticalLineToRelative(9.27f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(7f)
                verticalLineToRelative(-5.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.25f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(9.98f)
                curveToRelative(0f, -0.22f, -0.1f, -0.43f, -0.26f, -0.57f)
                lineToRelative(-6.75f, -5.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.98f, 0f)
                close()
                moveTo(8.5f, 17.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(7f, -1.5f)
                verticalLineToRelative(-1.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-6.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(7f)
                close()
                moveTo(4.75f, 21f)
                curveTo(3.78f, 21f, 3f, 20.22f, 3f, 19.25f)
                verticalLineTo(9.98f)
                curveToRelative(0f, -0.66f, 0.29f, -1.3f, 0.8f, -1.72f)
                lineToRelative(6.74f, -5.73f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.92f, 0f)
                lineToRelative(6.75f, 5.73f)
                curveToRelative(0.5f, 0.43f, 0.79f, 1.06f, 0.79f, 1.72f)
                verticalLineToRelative(9.27f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.75f)
                close()
            }
        }.build()
        return _HomeGarage24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeGarage24: ImageVector? = null
