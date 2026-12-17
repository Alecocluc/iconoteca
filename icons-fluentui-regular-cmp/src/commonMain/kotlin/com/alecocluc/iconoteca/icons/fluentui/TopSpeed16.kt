package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TopSpeed16: ImageVector
    get() {
        if (_TopSpeed16 != null) {
            return _TopSpeed16!!
        }
        _TopSpeed16 = ImageVector.Builder(
            name = "TopSpeed16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 4.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.75f, 0.62f)
                verticalLineToRelative(0.01f)
                lineToRelative(-0.02f, 0.04f)
                lineToRelative(-0.07f, 0.12f)
                lineToRelative(-0.22f, 0.44f)
                arcToRelative(123.22f, 123.22f, 0f, false, true, -1.47f, 2.8f)
                lineToRelative(-0.33f, 0.55f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.4f, -1.74f)
                arcTo(100.16f, 100.16f, 0f, false, true, 9f, 5.84f)
                lineToRelative(1.18f, -0.86f)
                lineToRelative(0.38f, -0.28f)
                lineToRelative(0.1f, -0.08f)
                lineToRelative(0.04f, -0.02f)
                close()
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, false, true, 3.73f, 12.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.53f, -0.84f)
                arcToRelative(6f, 6f, 0f, false, false, 2.78f, -4.58f)
                horizontalLineToRelative(-1.51f)
                curveToRelative(-0.27f, 0f, -0.47f, -0.23f, -0.47f, -0.5f)
                reflectiveCurveToRelative(0.2f, -0.5f, 0.47f, -0.5f)
                horizontalLineToRelative(1.5f)
                arcTo(6f, 6f, 0f, false, false, 8.5f, 2.02f)
                verticalLineToRelative(1.51f)
                curveToRelative(0f, 0.27f, -0.24f, 0.47f, -0.5f, 0.47f)
                curveToRelative(-0.27f, 0f, -0.5f, -0.2f, -0.5f, -0.47f)
                verticalLineToRelative(-1.5f)
                curveToRelative(-1.29f, 0.1f, -2.45f, 0.6f, -3.38f, 1.4f)
                lineTo(5.2f, 4.48f)
                curveToRelative(0.19f, 0.19f, 0.17f, 0.5f, -0.02f, 0.68f)
                curveToRelative(-0.19f, 0.2f, -0.5f, 0.22f, -0.69f, 0.03f)
                lineTo(3.42f, 4.13f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -1.4f, 3.37f)
                horizontalLineToRelative(1.51f)
                curveToRelative(0.27f, 0f, 0.47f, 0.23f, 0.47f, 0.5f)
                reflectiveCurveToRelative(-0.2f, 0.5f, -0.47f, 0.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(6f, 6f, 0f, false, false, 2.77f, 4.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.53f, 0.84f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
            }
        }.build()
        return _TopSpeed16!!
    }

@Suppress("ObjectPropertyName")
private var _TopSpeed16: ImageVector? = null
