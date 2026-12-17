package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Comment28: ImageVector
    get() {
        if (_Comment28 != null) {
            return _Comment28!!
        }
        _Comment28 = ImageVector.Builder(
            name = "Comment28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-3.5382f, -4.0908f), radius = 43.376f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.75f, 3f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 21f)
                horizontalLineTo(7f)
                verticalLineToRelative(3.3f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 2.77f, 1.41f)
                lineTo(16.31f, 21f)
                horizontalLineToRelative(5.94f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 17.25f)
                verticalLineTo(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 3f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _Comment28!!
    }

@Suppress("ObjectPropertyName")
private var _Comment28: ImageVector? = null
