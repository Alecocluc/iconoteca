package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Comment48: ImageVector
    get() {
        if (_Comment48 != null) {
            return _Comment48!!
        }
        _Comment48 = ImageVector.Builder(
            name = "Comment48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-5.23f, -5.72f), radius = 71.9357f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 13.25f)
                curveTo(4f, 9.25f, 7.25f, 6f, 11.25f, 6f)
                horizontalLineToRelative(25.5f)
                curveToRelative(4f, 0f, 7.25f, 3.25f, 7.25f, 7.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 4f, -3.25f, 7.25f, -7.25f, 7.25f)
                horizontalLineTo(26.4f)
                lineToRelative(-10.85f, 7.66f)
                arcTo(2.25f, 2.25f, 0f, false, true, 12f, 41.82f)
                verticalLineTo(36f)
                horizontalLineToRelative(-0.75f)
                curveTo(7.25f, 36f, 4f, 32.75f, 4f, 28.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _Comment48!!
    }

@Suppress("ObjectPropertyName")
private var _Comment48: ImageVector? = null
