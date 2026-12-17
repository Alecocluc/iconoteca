package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Phone32: ImageVector
    get() {
        if (_Phone32 != null) {
            return _Phone32!!
        }
        _Phone32 = ImageVector.Builder(
            name = "Phone32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFCB7DF8), 0.41f to Color(0xFF9C6CFE), 1f to Color(0xFF4E44DB), center = Offset(6.9972f, 1.1213f), radius = 36.1576f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 7f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(7f, 28.55f, 8.46f, 30f, 10.25f, 30f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(25f, 3.45f, 23.54f, 2f, 21.75f, 2f)
                horizontalLineToRelative(-11.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFFDECBFF), 1f to Color(0xFFD1D1FF), center = Offset(12.06f, 24.13f), radius = 10.4955f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 24f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _Phone32!!
    }

@Suppress("ObjectPropertyName")
private var _Phone32: ImageVector? = null
