package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.CloudDismiss20: ImageVector
    get() {
        if (_CloudDismiss20 != null) {
            return _CloudDismiss20!!
        }
        _CloudDismiss20 = ImageVector.Builder(
            name = "CloudDismiss20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFF367AF2), start = Offset(2.57f, 4.06f), end = Offset(9.56f, 14.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 2f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 9.62f)
                arcTo(3.33f, 3.33f, 0f, false, true, 14.72f, 13f)
                horizontalLineTo(5.28f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 9.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, true, 3.28f, -3.37f)
                horizontalLineToRelative(0.07f)
                curveTo(5.6f, 3.9f, 7.18f, 2f, 10f, 2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(2f, 7.41f), end = Offset(6.57f, 11.6f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 9.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                curveToRelative(0f, -1.93f, 1.57f, -3.25f, 3.5f, -3.25f)
                reflectiveCurveTo(9f, 7.57f, 9f, 9.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFFFFF), 1f to Color(0x00FCFCFC), start = Offset(6.96f, 2.56f), end = Offset(8.37f, 9.42f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 12f)
                curveToRelative(2.76f, 0f, 4.7f, -2.24f, 4.7f, -5f)
                reflectiveCurveTo(13f, 2f, 10f, 2f)
                curveTo(7.28f, 2f, 5.62f, 3.85f, 5.34f, 6.25f)
                horizontalLineToRelative(0.16f)
                curveTo(7.43f, 6.25f, 9f, 7.57f, 9f, 9.5f)
                curveToRelative(0f, 0.82f, -0.28f, 1.57f, -0.75f, 2.17f)
                curveToRelative(0.53f, 0.21f, 1.12f, 0.33f, 1.75f, 0.33f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.41f to Color(0xFF2C87F5), 1f to Color(0x002C87F5), center = Offset(5.7f, 10.19f), radius = 5.7843f, tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 12f)
                curveToRelative(2.76f, 0f, 4.7f, -2.24f, 4.7f, -5f)
                reflectiveCurveTo(13f, 2f, 10f, 2f)
                curveTo(7.28f, 2f, 5.62f, 3.85f, 5.34f, 6.25f)
                horizontalLineToRelative(0.16f)
                curveTo(7.43f, 6.25f, 9f, 7.57f, 9f, 9.5f)
                curveToRelative(0f, 0.82f, -0.28f, 1.57f, -0.75f, 2.17f)
                curveToRelative(0.53f, 0.21f, 1.12f, 0.33f, 1.75f, 0.33f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(9.33f, 1.31f), radius = 13.6588f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(14.65f, 6.25f)
                curveTo(14.4f, 3.92f, 12.82f, 2f, 10f, 2f)
                curveTo(7.18f, 2f, 5.59f, 3.9f, 5.35f, 6.25f)
                horizontalLineToRelative(-0.07f)
                arcTo(3.33f, 3.33f, 0f, false, false, 2f, 9.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 13f)
                horizontalLineToRelative(9.44f)
                arcTo(3.33f, 3.33f, 0f, false, false, 18f, 9.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, false, -3.28f, -3.37f)
                horizontalLineToRelative(-0.07f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.29f to Color(0xFF0D1F69), 1f to Color(0x000D1F69), center = Offset(13.5f, 14.5f), radius = 6.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(14.65f, 6.25f)
                curveTo(14.4f, 3.92f, 12.82f, 2f, 10f, 2f)
                curveTo(7.18f, 2f, 5.59f, 3.9f, 5.35f, 6.25f)
                horizontalLineToRelative(-0.07f)
                arcTo(3.33f, 3.33f, 0f, false, false, 2f, 9.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 13f)
                horizontalLineToRelative(9.44f)
                arcTo(3.33f, 3.33f, 0f, false, false, 18f, 9.62f)
                arcToRelative(3.33f, 3.33f, 0f, false, false, -3.28f, -3.37f)
                horizontalLineToRelative(-0.07f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFF83F54), 1f to Color(0xFFCA2134), start = Offset(10.41f, 9.56f), end = Offset(17.25f, 19.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 13.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFFECBE6), start = Offset(11.98f, 13.65f), end = Offset(13.77f, 15.52f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.65f, 11.65f)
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
        return _CloudDismiss20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudDismiss20: ImageVector? = null
