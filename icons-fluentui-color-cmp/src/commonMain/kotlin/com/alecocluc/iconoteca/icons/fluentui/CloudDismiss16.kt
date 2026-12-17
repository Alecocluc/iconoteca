package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CloudDismiss16: ImageVector
    get() {
        if (_CloudDismiss16 != null) {
            return _CloudDismiss16!!
        }
        _CloudDismiss16 = ImageVector.Builder(
            name = "CloudDismiss16",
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
            path(
                fill = Brush.radialGradient(0.38f to Color(0xFF0D1F69), 1f to Color(0x000D1F69), center = Offset(10.5f, 12f), radius = 7f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(4.03f, 5.5f)
                arcToRelative(4f, 4f, 0f, false, true, 7.94f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, 6.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -0.22f, -6.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(7.41f, 6.56f), end = Offset(14.25f, 16.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(8.98f, 10.65f), end = Offset(10.77f, 12.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.65f, 8.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(1.15f, 1.14f)
                lineToRelative(1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-1.14f, 1.15f)
                lineToRelative(1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.15f, -1.14f)
                lineToRelative(-1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(1.14f, -1.15f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _CloudDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDismiss16: ImageVector? = null
