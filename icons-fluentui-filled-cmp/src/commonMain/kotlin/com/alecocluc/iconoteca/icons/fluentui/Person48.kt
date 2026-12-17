package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person48: ImageVector
    get() {
        if (_Person48 != null) {
            return _Person48!!
        }
        _Person48 = ImageVector.Builder(
            name = "Person48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(12.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(15.85f, 43.16f, 19.79f, 44f, 24f, 44f)
                reflectiveCurveToRelative(8.15f, -0.84f, 11.08f, -2.62f)
                curveTo(38.06f, 39.57f, 40f, 36.76f, 40f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(40f, 29.9f, 38.1f, 28f, 35.75f, 28f)
                horizontalLineToRelative(-23.5f)
                close()
            }
        }.build()
        return _Person48!!
    }

@Suppress("ObjectPropertyName")
private var _Person48: ImageVector? = null
