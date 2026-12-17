package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareIos28: ImageVector
    get() {
        if (_ShareIos28 != null) {
            return _ShareIos28!!
        }
        _ShareIos28 = ImageVector.Builder(
            name = "ShareIos28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.28f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(0.44f, -4.35f), radius = 39.3836f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(6.53f, 9.03f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineTo(13f, 5.4f)
                verticalLineTo(18f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(5.04f, 5.05f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineTo(14.7f, 2.3f)
                close()
                moveTo(4f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ShareIos28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareIos28: ImageVector? = null
