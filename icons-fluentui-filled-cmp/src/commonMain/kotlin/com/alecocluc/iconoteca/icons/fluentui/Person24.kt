package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person24: ImageVector
    get() {
        if (_Person24 != null) {
            return _Person24!!
        }
        _Person24 = ImageVector.Builder(
            name = "Person24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.5f, 1.6f)
                curveTo(17.93f, 20.93f, 15.41f, 22f, 12f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _Person24!!
    }

@Suppress("ObjectPropertyName")
private var _Person24: ImageVector? = null
