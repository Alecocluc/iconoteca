package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Phone24: ImageVector
    get() {
        if (_Phone24 != null) {
            return _Phone24!!
        }
        _Phone24 = ImageVector.Builder(
            name = "Phone24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFCB7DF8), 0.41f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(6f, 1.38f), radius = 25.4368f, tileMode = TileMode.Clamp),
            ) {
                moveTo(15.75f, 2f)
                curveTo(16.99f, 2f, 18f, 3f, 18f, 4.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 22f, 6f, 21f, 6f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(6f, 3.01f, 7f, 2f, 8.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD1D1FF), center = Offset(9.38f, 18.1f), radius = 7.384f, tileMode = TileMode.Clamp),
            ) {
                moveTo(13.25f, 18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _Phone24!!
    }

@Suppress("ObjectPropertyName")
private var _Phone24: ImageVector? = null
