package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeSplit20: ImageVector
    get() {
        if (_HomeSplit20 != null) {
            return _HomeSplit20!!
        }
        _HomeSplit20 = ImageVector.Builder(
            name = "HomeSplit20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 2.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2f, 0f)
                lineTo(3.5f, 7.33f)
                curveToRelative(-0.32f, 0.29f, -0.5f, 0.7f, -0.5f, 1.12f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, -0.18f, -0.83f, -0.5f, -1.12f)
                lineTo(11f, 2.38f)
                close()
                moveToRelative(-1.33f, 0.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, 0f)
                lineToRelative(5.5f, 4.95f)
                curveToRelative(0.11f, 0.1f, 0.17f, 0.23f, 0.17f, 0.38f)
                verticalLineToRelative(7.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(8.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.17f, -0.38f)
                lineToRelative(5.5f, -4.95f)
                close()
                moveToRelative(0.83f, 10.38f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
                moveTo(10f, 9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(0.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _HomeSplit20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeSplit20: ImageVector? = null
