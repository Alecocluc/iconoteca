package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ShareIos24: ImageVector
    get() {
        if (_ShareIos24 != null) {
            return _ShareIos24!!
        }
        _ShareIos24 = ImageVector.Builder(
            name = "ShareIos24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.radialGradient(0.28f to Color(0xFF0FAFFF), 1f to Color(0xFF0078D4), center = Offset(0.9f, -3.25f), radius = 32.4136f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12.7f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(6.03f, 7.53f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.42f)
                lineTo(11f, 5.4f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5.41f)
                lineToRelative(3.54f, 3.55f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, -1.42f)
                lineTo(12.7f, 2.3f)
                close()
                moveTo(4f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-11f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 17.5f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ShareIos24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareIos24: ImageVector? = null
