package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Code16: ImageVector
    get() {
        if (_Code16 != null) {
            return _Code16!!
        }
        _Code16 = ImageVector.Builder(
            name = "Code16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFC76EFB), 1f to Color(0xFF8B52F4), start = Offset(1.65f, 2.05f), end = Offset(13.5f, 15.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.9f, 2.81f)
                curveToRelative(0.38f, 0.17f, 0.55f, 0.62f, 0.39f, 1f)
                lineToRelative(-4f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.38f, -0.61f)
                lineToRelative(4f, -9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, -0.39f)
                close()
                moveTo(4.5f, 5.2f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.75f, 0.06f, 1.06f)
                lineTo(3f, 8f)
                lineToRelative(1.56f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.12f, 1f)
                lineToRelative(-2f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1f)
                lineToRelative(2f, -2.25f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4.5f, 5.2f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.06f)
                lineToRelative(2f, 2.25f)
                curveToRelative(0.25f, 0.29f, 0.25f, 0.71f, 0f, 1f)
                lineToRelative(-2f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.12f, -1f)
                lineTo(13f, 8f)
                lineToRelative(-1.56f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.06f, -1.06f)
                close()
            }
        }.build()
        return _Code16!!
    }

@Suppress("ObjectPropertyName")
private var _Code16: ImageVector? = null
