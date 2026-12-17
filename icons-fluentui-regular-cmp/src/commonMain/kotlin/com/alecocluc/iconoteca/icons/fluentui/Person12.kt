package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Person12: ImageVector
    get() {
        if (_Person12 != null) {
            return _Person12!!
        }
        _Person12 = ImageVector.Builder(
            name = "Person12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(5f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(3.5f, 3f)
                horizontalLineToRelative(-5f)
                curveTo(2.67f, 6f, 2f, 6.67f, 2f, 7.5f)
                curveToRelative(0f, 1.12f, 0.46f, 2.01f, 1.21f, 2.61f)
                curveToRelative(0.74f, 0.6f, 1.74f, 0.89f, 2.79f, 0.89f)
                reflectiveCurveToRelative(2.05f, -0.29f, 2.79f, -0.89f)
                curveTo(9.54f, 9.51f, 10f, 8.61f, 10f, 7.5f)
                curveTo(10f, 6.67f, 9.33f, 6f, 8.5f, 6f)
                close()
                moveToRelative(-5f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                curveToRelative(0f, 0.82f, -0.32f, 1.42f, -0.84f, 1.83f)
                curveToRelative(-0.52f, 0.43f, -1.28f, 0.67f, -2.16f, 0.67f)
                curveToRelative(-0.88f, 0f, -1.64f, -0.24f, -2.16f, -0.67f)
                arcTo(2.25f, 2.25f, 0f, false, true, 3f, 7.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Person12!!
    }

@Suppress("ObjectPropertyName")
private var _Person12: ImageVector? = null
