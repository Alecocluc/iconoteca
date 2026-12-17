package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Cloud16: ImageVector
    get() {
        if (_Cloud16 != null) {
            return _Cloud16!!
        }
        _Cloud16 = ImageVector.Builder(
            name = "Cloud16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(1.5f, 3.88f), end = Offset(7.95f, 13.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.03f, 5.5f)
                arcToRelative(4f, 4f, 0f, false, true, 7.94f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, 6.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, -6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(1f, 6.61f), end = Offset(5.38f, 10.49f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(7.5f, 8.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, -6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 6.5f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(5.41f, 2.45f), end = Offset(6.47f, 7.97f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(8f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, -3.97f, -4.5f)
                horizontalLineToRelative(0.22f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.03f, 4.43f)
                curveToRelative(0.23f, 0.05f, 0.47f, 0.07f, 0.72f, 0.07f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(4.34f, 8.55f), radius = 4.8776f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, -3.97f, -4.5f)
                horizontalLineToRelative(0.22f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.03f, 4.43f)
                curveToRelative(0.23f, 0.05f, 0.47f, 0.07f, 0.72f, 0.07f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(7.42f, 1.38f), radius = 12.3236f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(4.03f, 5.5f)
                arcToRelative(4f, 4f, 0f, false, true, 7.94f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, 6.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, -6.5f)
                close()
            }
        }.build()
        return _Cloud16!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud16: ImageVector? = null
