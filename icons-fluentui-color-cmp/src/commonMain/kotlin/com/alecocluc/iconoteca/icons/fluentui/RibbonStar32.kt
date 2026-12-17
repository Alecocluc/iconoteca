package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.RibbonStar32: ImageVector
    get() {
        if (_RibbonStar32 != null) {
            return _RibbonStar32!!
        }
        _RibbonStar32 = ImageVector.Builder(
            name = "RibbonStar32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFF163697), 1f to Color(0xFF29C3FF), center = Offset(16f, 17.65f), radius = 16.8444f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 19.31f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.51f, 0.86f)
                lineToRelative(4.49f, -2.7f)
                lineToRelative(4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, false, 22f, 29f)
                verticalLineToRelative(-9.69f)
                arcToRelative(11.45f, 11.45f, 0f, false, true, -12f, 0f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.77f to Color(0xFFFFCD0F), 0.99f to Color(0xFFE67505), center = Offset(-37.2164f, -68.0105f), radius = 111.635f, tileMode = TileMode.Clamp),
            ) {
                moveTo(22f, 20f)
                arcToRelative(9.96f, 9.96f, 0f, false, true, -12.36f, -0.28f)
                arcTo(10f, 10f, 0f, true, true, 22f, 20f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFB03111), 1f to Color(0xFFE67505), center = Offset(18.5f, 16.55f), radius = 17.4399f, tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.34f, 7.2f)
                lineToRelative(1.34f, 2.73f)
                lineToRelative(3f, 0.43f)
                curveToRelative(0.3f, 0.05f, 0.43f, 0.43f, 0.2f, 0.64f)
                lineToRelative(-2.16f, 2.12f)
                lineToRelative(0.5f, 2.99f)
                curveToRelative(0.06f, 0.3f, -0.26f, 0.54f, -0.54f, 0.4f)
                lineTo(16f, 15.08f)
                lineToRelative(-2.68f, 1.41f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.55f, -0.4f)
                lineToRelative(0.52f, -2.98f)
                lineTo(11.1f, 11f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, 0.21f, -0.64f)
                lineToRelative(3f, -0.43f)
                lineToRelative(1.34f, -2.72f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, 0.68f, 0f)
                close()
            }
        }.build()
        return _RibbonStar32!!
    }

@Suppress("ObjectPropertyName")
private var _RibbonStar32: ImageVector? = null
