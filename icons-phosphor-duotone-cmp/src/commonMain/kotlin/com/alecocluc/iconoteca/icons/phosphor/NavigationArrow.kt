package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NavigationArrow: ImageVector
    get() {
        if (_NavigationArrow != null) {
            return _NavigationArrow!!
        }
        _NavigationArrow = ImageVector.Builder(
            name = "NavigationArrow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(226.35f, 121f)
                lineTo(149.8f, 144.5f)
                arcToRelative(8f, 8f, 0f, false, false, -5.3f, 5.3f)
                lineTo(121f, 226.35f)
                arcToRelative(8f, 8f, 0f, false, true, -15.21f, 0.27f)
                lineToRelative(-65.28f, -176f)
                arcTo(8f, 8f, 0f, false, true, 50.63f, 40.46f)
                lineToRelative(176f, 65.28f)
                arcTo(8f, 8f, 0f, false, true, 226.35f, 121f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.33f, 98.21f)
                lineTo(53.41f, 33f)
                lineToRelative(-0.16f, -0.05f)
                arcTo(16f, 16f, 0f, false, false, 32.9f, 53.25f)
                arcToRelative(1f, 1f, 0f, false, false, 0.05f, 0.16f)
                lineTo(98.21f, 229.33f)
                arcTo(15.77f, 15.77f, 0f, false, false, 113.28f, 240f)
                horizontalLineToRelative(0.3f)
                arcToRelative(15.77f, 15.77f, 0f, false, false, 15f, -11.29f)
                lineToRelative(23.56f, -76.56f)
                lineToRelative(76.56f, -23.56f)
                arcToRelative(16f, 16f, 0f, false, false, 0.62f, -30.38f)
                close()
                moveTo(224f, 113.3f)
                lineToRelative(-76.56f, 23.56f)
                arcToRelative(16f, 16f, 0f, false, false, -10.58f, 10.58f)
                lineTo(113.3f, 224f)
                horizontalLineToRelative(0f)
                lineToRelative(-0.06f, -0.17f)
                lineTo(48f, 48f)
                lineToRelative(175.82f, 65.22f)
                lineToRelative(0.16f, 0.06f)
                close()
            }
        }.build()
        return _NavigationArrow!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationArrow: ImageVector? = null
