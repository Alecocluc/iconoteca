package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MathFormula32: ImageVector
    get() {
        if (_MathFormula32 != null) {
            return _MathFormula32!!
        }
        _MathFormula32 = ImageVector.Builder(
            name = "MathFormula32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.09f, 4.4f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, -4.1f, 1.8f)
                lineTo(12.8f, 9f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.36f)
                lineTo(11.49f, 26.3f)
                arcToRelative(4.53f, 4.53f, 0f, false, true, -7.67f, 2.9f)
                lineToRelative(-0.52f, -0.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.43f)
                lineToRelative(0.51f, 0.5f)
                arcToRelative(2.53f, 2.53f, 0f, false, false, 4.28f, -1.62f)
                lineTo(10.63f, 11f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2.78f)
                lineTo(11f, 6.04f)
                arcToRelative(4.53f, 4.53f, 0f, false, true, 7.33f, -3.2f)
                lineToRelative(0.8f, 0.62f)
                arcToRelative(1f, 1f, 0f, true, true, -1.25f, 1.57f)
                lineToRelative(-0.8f, -0.63f)
                close()
                moveToRelative(-0.88f, 11.87f)
                curveToRelative(0.56f, -0.5f, 1.44f, -0.3f, 1.75f, 0.38f)
                lineToRelative(1.86f, 4.11f)
                lineToRelative(-5.53f, 5.53f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.41f)
                lineToRelative(4.99f, -4.99f)
                lineToRelative(1.57f, 3.48f)
                curveToRelative(0.9f, 2f, 3.54f, 2.46f, 5.07f, 0.89f)
                lineToRelative(0.38f, -0.39f)
                arcToRelative(1f, 1f, 0f, true, false, -1.44f, -1.4f)
                lineToRelative(-0.37f, 0.4f)
                curveToRelative(-0.55f, 0.55f, -1.5f, 0.39f, -1.81f, -0.33f)
                lineTo(22.2f, 21.2f)
                lineToRelative(5.5f, -5.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.41f)
                lineToRelative(-4.96f, 4.96f)
                lineToRelative(-1.55f, -3.42f)
                arcToRelative(3.12f, 3.12f, 0f, false, false, -4.89f, -1.07f)
                lineToRelative(-0.55f, 0.48f)
                arcToRelative(1f, 1f, 0f, false, false, 1.32f, 1.5f)
                lineToRelative(0.55f, -0.47f)
                close()
            }
        }.build()
        return _MathFormula32!!
    }

@Suppress("ObjectPropertyName")
private var _MathFormula32: ImageVector? = null
