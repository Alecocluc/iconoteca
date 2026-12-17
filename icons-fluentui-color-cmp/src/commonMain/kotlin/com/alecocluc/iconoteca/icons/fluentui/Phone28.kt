package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Phone28: ImageVector
    get() {
        if (_Phone28 != null) {
            return _Phone28!!
        }
        _Phone28 = ImageVector.Builder(
            name = "Phone28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFCB7DF8), 0.41f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(7f, 1.25f), radius = 30.3487f, tileMode = TileMode.Clamp),
            ) {
                moveTo(7f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9.75f, 2f)
                horizontalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18.25f, 26f)
                horizontalLineToRelative(-8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7f, 23.25f)
                verticalLineTo(4.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD1D1FF), center = Offset(10.72f, 21.1f), radius = 8.383f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.25f, 21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Phone28!!
    }

@Suppress("ObjectPropertyName")
private var _Phone28: ImageVector? = null
