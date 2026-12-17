package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MathFormula16: ImageVector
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
                moveTo(8.75f, 1.5f)
                arcToRelative(2.65f, 2.65f, 0f, false, false, -4.23f, 1.95f)
                lineTo(4.45f, 4.5f)
                horizontalLineToRelative(-0.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.6f)
                lineToRelative(-0.42f, 6.3f)
                curveToRelative(-0.06f, 0.82f, -0.9f, 1.37f, -1.68f, 1.08f)
                lineToRelative(-0.24f, -0.09f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.52f, 1.41f)
                lineToRelative(0.25f, 0.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.69f, -2.4f)
                lineTo(5.85f, 6f)
                horizontalLineToRelative(1.4f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-1.3f)
                lineToRelative(0.07f, -0.95f)
                curveToRelative(0.06f, -0.92f, 1.1f, -1.4f, 1.83f, -0.85f)
                lineToRelative(0.2f, 0.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.9f, -1.2f)
                lineToRelative(-0.2f, -0.15f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.64f, 7.67f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.34f, -0.28f)
                lineToRelative(-0.33f, 0.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(0.33f, -0.33f)
                lineToRelative(1.2f, 1.94f)
                lineToRelative(-2.34f, 2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2.08f, -2.08f)
                lineToRelative(1f, 1.63f)
                curveToRelative(0.51f, 0.83f, 1.66f, 0.96f, 2.34f, 0.28f)
                lineToRelative(0.33f, -0.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-0.33f, 0.33f)
                lineToRelative(-1.2f, -1.94f)
                lineToRelative(2.34f, -2.33f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(10.64f, 9.3f)
                lineToRelative(-1f, -1.63f)
                close()
            }
        }.build()
        return _MathFormula16!!
    }

@Suppress("ObjectPropertyName")
private var _MathFormula16: ImageVector? = null
