package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Cloud24: ImageVector
    get() {
        if (_Cloud24 != null) {
            return _Cloud24!!
        }
        _Cloud24 = ImageVector.Builder(
            name = "Cloud24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(2.71f, 6.63f), end = Offset(11.68f, 19.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.08f, 9.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17.5f, 18f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(2f, 10.54f), end = Offset(8.07f, 15.91f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(11f, 13.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(8.15f, 4.67f), end = Offset(9.74f, 12.95f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 16f)
                arcToRelative(6f, 6f, 0f, true, false, -5.92f, -6.98f)
                lineTo(6.5f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.88f, 6.78f)
                arcTo(6f, 6f, 0f, false, false, 12f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(6.55f, 13.82f), radius = 7.2983f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 16f)
                arcToRelative(6f, 6f, 0f, true, false, -5.92f, -6.98f)
                lineTo(6.5f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.88f, 6.78f)
                arcTo(6f, 6f, 0f, false, false, 12f, 16f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(11.17f, 3.13f), radius = 17.3211f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6.08f, 9.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17.5f, 18f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
            }
        }.build()
        return _Cloud24!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud24: ImageVector? = null
