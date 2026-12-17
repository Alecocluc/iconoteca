package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Forward10: ImageVector
    get() {
        if (_Forward10 != null) {
            return _Forward10!!
        }
        _Forward10 = ImageVector.Builder(
            name = "Forward10",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 13f)
                curveToRelative(0f, 3.31f, -2.69f, 6f, -6f, 6f)
                reflectiveCurveToRelative(-6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                verticalLineToRelative(4f)
                lineToRelative(5f, -5f)
                lineToRelative(-5f, -5f)
                verticalLineToRelative(4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                horizontalLineToRelative(-2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.86f, 15.94f)
                verticalLineToRelative(-4.27f)
                horizontalLineToRelative(-0.09f)
                lineTo(9f, 12.3f)
                verticalLineToRelative(0.69f)
                lineToRelative(1.01f, -0.31f)
                verticalLineToRelative(3.26f)
                close()
                moveToRelative(1.39f, -2.5f)
                verticalLineToRelative(0.74f)
                curveToRelative(0f, 1.9f, 1.31f, 1.82f, 1.44f, 1.82f)
                curveToRelative(0.14f, 0f, 1.44f, 0.09f, 1.44f, -1.82f)
                verticalLineToRelative(-0.74f)
                curveToRelative(0f, -1.9f, -1.31f, -1.82f, -1.44f, -1.82f)
                curveToRelative(-0.14f, 0f, -1.44f, -0.09f, -1.44f, 1.82f)
                close()
                moveToRelative(2.04f, -0.12f)
                verticalLineToRelative(0.97f)
                curveToRelative(0f, 0.77f, -0.21f, 1.03f, -0.59f, 1.03f)
                reflectiveCurveToRelative(-0.6f, -0.26f, -0.6f, -1.03f)
                verticalLineToRelative(-0.97f)
                curveToRelative(0f, -0.75f, 0.22f, -1.01f, 0.59f, -1.01f)
                curveToRelative(0.38f, -0.01f, 0.6f, 0.26f, 0.6f, 1.01f)
                close()
            }
        }.build()
        return _Forward10!!
    }

@Suppress("ObjectPropertyName")
private var _Forward10: ImageVector? = null
