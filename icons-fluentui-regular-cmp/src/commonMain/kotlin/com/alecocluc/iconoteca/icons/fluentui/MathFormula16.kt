package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MathFormula16: ImageVector
    get() {
        if (_MathFormula16 != null) {
            return _MathFormula16!!
        }
        _MathFormula16 = ImageVector.Builder(
            name = "MathFormula16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.33f, 1.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.52f, 2.1f)
                lineTo(4.7f, 5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.13f)
                lineToRelative(-0.44f, 6.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.11f, 1.26f)
                lineToRelative(-0.38f, -0.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.92f)
                lineToRelative(0.37f, 0.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.52f, -2.12f)
                lineTo(5.63f, 6f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(5.7f)
                lineToRelative(0.1f, -1.6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, -1.26f)
                lineToRelative(0.37f, 0.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.42f, -0.92f)
                lineToRelative(-0.38f, -0.16f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.16f, 8.05f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.4f, 0.05f)
                lineToRelative(1.32f, 2.32f)
                lineToRelative(-2.73f, 2.73f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2.54f, -2.53f)
                lineToRelative(1.19f, 2.08f)
                curveToRelative(0.4f, 0.71f, 1.39f, 0.84f, 1.97f, 0.26f)
                lineToRelative(0.3f, -0.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.71f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.4f, -0.05f)
                lineToRelative(-1.33f, -2.32f)
                lineToRelative(2.73f, -2.73f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineTo(10.6f, 9.68f)
                lineTo(9.42f, 7.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.97f, -0.26f)
                lineToRelative(-0.3f, 0.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.71f)
                lineToRelative(0.3f, -0.3f)
                close()
            }
        }.build()
        return _MathFormula16!!
    }

@Suppress("ObjectPropertyName")
private var _MathFormula16: ImageVector? = null
