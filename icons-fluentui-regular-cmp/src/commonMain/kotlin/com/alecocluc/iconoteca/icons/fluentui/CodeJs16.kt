package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeJs16: ImageVector
    get() {
        if (_CodeJs16 != null) {
            return _CodeJs16!!
        }
        _CodeJs16 = ImageVector.Builder(
            name = "CodeJs16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(3.68f, 3.03f)
                curveTo(9.63f, 7.14f, 9f, 6.86f, 9f, 6.25f)
                curveTo(9f, 5.33f, 9.8f, 5f, 10.5f, 5f)
                reflectiveCurveToRelative(1.5f, 0.33f, 1.5f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(2.28f, 2.28f, 0f, false, false, -1.57f, -2.15f)
                arcToRelative(3.22f, 3.22f, 0f, false, false, -1.86f, 0f)
                arcTo(2.28f, 2.28f, 0f, false, false, 8f, 6.25f)
                curveToRelative(0f, 1.35f, 1.29f, 1.83f, 2.32f, 2.22f)
                curveToRelative(1.04f, 0.39f, 1.68f, 0.67f, 1.68f, 1.28f)
                curveToRelative(0f, 0.92f, -0.8f, 1.25f, -1.5f, 1.25f)
                reflectiveCurveTo(9f, 10.67f, 9f, 9.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcTo(2.28f, 2.28f, 0f, false, false, 10.5f, 12f)
                arcTo(2.28f, 2.28f, 0f, false, false, 13f, 9.75f)
                curveToRelative(0f, -1.35f, -1.29f, -1.83f, -2.32f, -2.22f)
                close()
            }
        }.build()
        return _CodeJs16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeJs16: ImageVector? = null
