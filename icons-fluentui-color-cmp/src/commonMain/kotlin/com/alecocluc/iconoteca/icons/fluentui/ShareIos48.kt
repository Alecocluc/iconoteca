package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareIos48: ImageVector
    get() {
        if (_ShareIos48 != null) {
            return _ShareIos48!!
        }
        _ShareIos48 = ImageVector.Builder(
            name = "ShareIos48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.28f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(1.81f, -6.5f), radius = 64.8272f, tileMode = TileMode.Clamp),
            ) {
                moveTo(25.06f, 4.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-11.5f, 11.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineToRelative(8.94f, -8.94f)
                verticalLineTo(30.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineTo(9.12f)
                lineToRelative(8.94f, 8.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineToRelative(-11.5f, -11.5f)
                close()
                moveTo(7.5f, 22f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(12f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(23f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-12f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(12f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, 6.5f)
                horizontalLineToRelative(-23f)
                arcTo(6.5f, 6.5f, 0f, false, true, 6f, 35.5f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                close()
            }
        }.build()
        return _ShareIos48!!
    }

@Suppress("ObjectPropertyName")
private var _ShareIos48: ImageVector? = null
