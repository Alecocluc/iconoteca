package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CloudWords24: ImageVector
    get() {
        if (_CloudWords24 != null) {
            return _CloudWords24!!
        }
        _CloudWords24 = ImageVector.Builder(
            name = "CloudWords24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(2.71f, 7.63f), end = Offset(11.68f, 20.93f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.08f, 10.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17.5f, 19f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(2f, 11.54f), end = Offset(8.07f, 16.91f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(11f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(8.15f, 5.67f), end = Offset(9.74f, 13.95f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 17f)
                arcToRelative(6f, 6f, 0f, true, false, -5.92f, -6.98f)
                lineTo(6.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.88f, 6.78f)
                arcTo(6f, 6f, 0f, false, false, 12f, 17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(6.55f, 14.82f), radius = 7.2983f, tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 17f)
                arcToRelative(6f, 6f, 0f, true, false, -5.92f, -6.98f)
                lineTo(6.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.88f, 6.78f)
                arcTo(6f, 6f, 0f, false, false, 12f, 17f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(11.17f, 4.13f), radius = 17.3211f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6.08f, 10.02f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcTo(4.5f, 4.5f, 0f, false, true, 17.5f, 19f)
                horizontalLineToRelative(-11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFFFFFFF), start = Offset(22.83f, 18.67f), end = Offset(16.2f, 1.95f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(10f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(-4.5f, 4.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(8.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _CloudWords24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudWords24: ImageVector? = null
