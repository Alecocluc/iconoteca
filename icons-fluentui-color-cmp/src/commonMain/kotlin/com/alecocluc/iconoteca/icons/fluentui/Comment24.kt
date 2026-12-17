package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Comment24: ImageVector
    get() {
        if (_Comment24 != null) {
            return _Comment24!!
        }
        _Comment24 = ImageVector.Builder(
            name = "Comment24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFAB500), 0.54f to Color(0xFFFE8401), 1f to Color(0xFFFB5937), center = Offset(-2.6135f, -2.845f), radius = 35.9314f, tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 6.25f)
                verticalLineToRelative(8.5f)
                curveTo(2f, 16.55f, 3.46f, 18f, 5.25f, 18f)
                horizontalLineTo(6f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2f, 1f)
                lineTo(13f, 18f)
                horizontalLineToRelative(5.75f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                curveTo(22f, 4.45f, 20.54f, 3f, 18.75f, 3f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Comment24!!
    }

@Suppress("ObjectPropertyName")
private var _Comment24: ImageVector? = null
