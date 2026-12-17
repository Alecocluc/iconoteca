package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.RibbonStar20: ImageVector
    get() {
        if (_RibbonStar20 != null) {
            return _RibbonStar20!!
        }
        _RibbonStar20 = ImageVector.Builder(
            name = "RibbonStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(10f, 10.49f), radius = 10.2442f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12.75f)
                curveToRelative(1.49f, 0f, 2.87f, -0.46f, 4f, -1.25f)
                verticalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(10f, 16f)
                lineToRelative(-3.2f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-6f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 4f, 1.25f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-21.9307f, -40.0074f), radius = 66.981f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 8f)
                arcTo(6f, 6f, 0f, true, true, 4f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFB03111), 1f to Color(0xFFE67505), center = Offset(11.44f, 10.47f), radius = 9.9921f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.16f, 5.1f)
                arcToRelative(0.18f, 0.18f, 0f, false, false, -0.31f, 0f)
                lineToRelative(-0.72f, 1.55f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, -0.14f, 0.1f)
                lineToRelative(-1.7f, 0.2f)
                curveToRelative(-0.15f, 0.02f, -0.2f, 0.2f, -0.1f, 0.3f)
                lineToRelative(1.26f, 1.17f)
                curveToRelative(0.05f, 0.04f, 0.07f, 0.1f, 0.05f, 0.16f)
                lineToRelative(-0.33f, 1.68f)
                curveToRelative(-0.03f, 0.15f, 0.13f, 0.26f, 0.26f, 0.19f)
                lineToRelative(1.49f, -0.84f)
                arcToRelative(0.17f, 0.17f, 0f, false, true, 0.17f, 0f)
                lineToRelative(1.5f, 0.84f)
                curveToRelative(0.12f, 0.07f, 0.28f, -0.04f, 0.25f, -0.19f)
                lineToRelative(-0.33f, -1.68f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, 0.05f, -0.16f)
                lineToRelative(1.26f, -1.16f)
                arcToRelative(0.17f, 0.17f, 0f, false, false, -0.1f, -0.3f)
                lineToRelative(-1.7f, -0.2f)
                arcToRelative(0.18f, 0.18f, 0f, false, true, -0.14f, -0.1f)
                lineToRelative(-0.72f, -1.56f)
                close()
            }
        }.build()
        return _RibbonStar20!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar20: ImageVector? = null
