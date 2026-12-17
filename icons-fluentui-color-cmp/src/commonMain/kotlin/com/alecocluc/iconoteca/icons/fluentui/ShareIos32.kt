package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareIos32: ImageVector
    get() {
        if (_ShareIos32 != null) {
            return _ShareIos32!!
        }
        _ShareIos32 = ImageVector.Builder(
            name = "ShareIos32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.28f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(-0.0209f, -5.4565f), radius = 46.3543f, tileMode = TileMode.Clamp),
            ) {
                moveTo(16.88f, 2.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, 0f)
                lineToRelative(-7.75f, 7.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(5.62f, -5.61f)
                verticalLineToRelative(14.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(6.27f)
                lineToRelative(5.62f, 5.61f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-7.75f, -7.75f)
                close()
                moveTo(5.5f, 16.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(8.25f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(8.25f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-17f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-8.25f)
                close()
            }
        }.build()
        return _ShareIos32!!
    }

@Suppress("ObjectPropertyName")
private var _ShareIos32: ImageVector? = null
