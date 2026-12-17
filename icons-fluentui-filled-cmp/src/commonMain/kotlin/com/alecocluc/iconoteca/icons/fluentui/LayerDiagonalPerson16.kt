package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayerDiagonalPerson16: ImageVector
    get() {
        if (_LayerDiagonalPerson16 != null) {
            return _LayerDiagonalPerson16!!
        }
        _LayerDiagonalPerson16 = ImageVector.Builder(
            name = "LayerDiagonalPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.63f)
                verticalLineTo(9.9f)
                curveToRelative(-0.97f, 0.35f, -2f, -0.37f, -2f, -1.4f)
                verticalLineTo(4.3f)
                curveTo(0f, 3.3f, 0.6f, 2.4f, 1.52f, 2f)
                lineTo(5.9f, 0.12f)
                curveToRelative(0.91f, -0.39f, 1.92f, 0.2f, 2.07f, 1.14f)
                lineToRelative(-0.03f, 0.02f)
                lineToRelative(-4.5f, 2.08f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.63f)
                close()
                moveToRelative(3f, 2.01f)
                verticalLineToRelative(4.27f)
                curveToRelative(-0.97f, 0.35f, -2f, -0.37f, -2f, -1.41f)
                verticalLineTo(5.64f)
                curveToRelative(0f, -0.6f, 0.36f, -1.14f, 0.9f, -1.37f)
                lineToRelative(5f, -2.15f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, 1.3f)
                lineTo(6.52f, 5.36f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.65f)
                close()
                moveToRelative(9f, -2.14f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, -1.38f)
                lineToRelative(-5f, 2.15f)
                curveToRelative(-0.54f, 0.23f, -0.9f, 0.77f, -0.9f, 1.37f)
                verticalLineToRelative(4.86f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.02f, 1.4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.25f, -2.9f)
                arcTo(3f, 3f, 0f, false, true, 14f, 6.41f)
                verticalLineToRelative(-0.9f)
                close()
                moveToRelative(0.5f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(1.5f, 4.5f)
                curveToRelative(0f, 1.25f, -1f, 2.5f, -3.5f, 2.5f)
                reflectiveCurveTo(9f, 14.75f, 9f, 13.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                close()
            }
        }.build()
        return _LayerDiagonalPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonalPerson16: ImageVector? = null
