package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Comment20: ImageVector
    get() {
        if (_Comment20 != null) {
            return _Comment20!!
        }
        _Comment20 = ImageVector.Builder(
            name = "Comment20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-1.6919f, -1.6156f), radius = 28.5343f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6.8f, 17.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -0.2f)
                arcToRelative(0.98f, 0.98f, 0f, false, true, -0.2f, -0.59f)
                verticalLineToRelative(-2.17f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.58f, 2.58f, 0f, false, true, 2f, 12.28f)
                verticalLineTo(5.57f)
                arcTo(2.58f, 2.58f, 0f, false, true, 4.6f, 3f)
                horizontalLineToRelative(10.8f)
                curveTo(16.84f, 3f, 18f, 4.15f, 18f, 5.57f)
                verticalLineToRelative(6.7f)
                arcToRelative(2.58f, 2.58f, 0f, false, true, -2.6f, 2.57f)
                horizontalLineToRelative(-4.59f)
                lineTo(6.8f, 17.8f)
                close()
            }
        }.build()
        return _Comment20!!
    }

@Suppress("ObjectPropertyName")
private var _Comment20: ImageVector? = null
