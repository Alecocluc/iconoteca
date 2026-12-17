package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CodeTs16: ImageVector
    get() {
        if (_CodeTs16 != null) {
            return _CodeTs16!!
        }
        _CodeTs16 = ImageVector.Builder(
            name = "CodeTs16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 9.75f)
                arcTo(2.28f, 2.28f, 0f, false, true, 10.5f, 12f)
                arcTo(2.28f, 2.28f, 0f, false, true, 8f, 9.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                curveToRelative(0f, 0.92f, 0.8f, 1.25f, 1.5f, 1.25f)
                reflectiveCurveToRelative(1.5f, -0.33f, 1.5f, -1.25f)
                curveToRelative(0f, -0.6f, -0.63f, -0.89f, -1.68f, -1.28f)
                curveTo(9.28f, 8.07f, 8f, 7.6f, 8f, 6.25f)
                arcTo(2.28f, 2.28f, 0f, false, true, 10.5f, 4f)
                arcTo(2.28f, 2.28f, 0f, false, true, 13f, 6.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                curveTo(12f, 5.33f, 11.2f, 5f, 10.5f, 5f)
                reflectiveCurveTo(9f, 5.33f, 9f, 6.25f)
                curveToRelative(0f, 0.61f, 0.63f, 0.9f, 1.68f, 1.28f)
                curveToRelative(1.04f, 0.4f, 2.32f, 0.87f, 2.32f, 2.22f)
                close()
                moveTo(6.75f, 4f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
            }
        }.build()
        return _CodeTs16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeTs16: ImageVector? = null
