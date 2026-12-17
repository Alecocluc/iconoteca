package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Briefcase48: ImageVector
    get() {
        if (_Briefcase48 != null) {
            return _Briefcase48!!
        }
        _Briefcase48 = ImageVector.Builder(
            name = "Briefcase48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF163697), start = Offset(15.16f, 5.27f), end = Offset(19.67f, 18.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(27.75f, 4f)
                curveTo(30.1f, 4f, 32f, 5.9f, 32f, 8.25f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.63f)
                lineToRelative(-8.13f, 4.7f)
                lineToRelative(-8.59f, -4.7f)
                horizontalLineTo(16f)
                verticalLineTo(8.25f)
                curveTo(16f, 5.9f, 17.9f, 4f, 20.25f, 4f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-7.5f, 2.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(11f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(7.29f, 24.56f), end = Offset(18.02f, 59.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 21f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(12.75f)
                curveTo(42f, 37.2f, 39.2f, 40f, 35.75f, 40f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 33.75f)
                verticalLineTo(21f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF194694), 0.75f to Color(0x00367AF2), center = Offset(24f, 21f), radius = 19f, tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 21f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(12.75f)
                curveTo(42f, 37.2f, 39.2f, 40f, 35.75f, 40f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 33.75f)
                verticalLineTo(21f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF80F1E6), 0.55f to Color(0xFF40C4F5), 1f to Color(0xFF00A2FA), start = Offset(9.6f, 12.66f), end = Offset(27.25f, 32.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 18.25f)
                curveTo(6f, 14.8f, 8.8f, 12f, 12.25f, 12f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 12f, 42f, 14.8f, 42f, 18.25f)
                verticalLineToRelative(6f)
                arcTo(3.75f, 3.75f, 0f, false, true, 38.25f, 28f)
                horizontalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6f, 24.25f)
                verticalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB8F5FF), 0.84f to Color(0xFF7CECFF), start = Offset(24f, 23f), end = Offset(24f, 31f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 23f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _Briefcase48!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase48: ImageVector? = null
