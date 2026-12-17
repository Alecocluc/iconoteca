package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Briefcase24: ImageVector
    get() {
        if (_Briefcase24 != null) {
            return _Briefcase24!!
        }
        _Briefcase24 = ImageVector.Builder(
            name = "Briefcase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF163697), start = Offset(7.64f, 2.63f), end = Offset(9.95f, 9.25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.75f, 2f)
                curveTo(14.99f, 2f, 16f, 3f, 16f, 4.25f)
                verticalLineTo(6f)
                lineToRelative(-4f, 2.31f)
                lineTo(8f, 6f)
                verticalLineTo(4.25f)
                curveTo(8f, 3.01f, 9f, 2f, 10.25f, 2f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(-3.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(3.64f, 12.69f), end = Offset(8.5f, 29.27f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 11f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 16.75f)
                verticalLineTo(11f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF194694), 0.75f to Color(0x00367AF2), center = Offset(12f, 11f), radius = 9f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 11f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 16.75f)
                verticalLineTo(11f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF80F1E6), 0.55f to Color(0xFF40C4F5), 1f to Color(0xFF00A2FA), start = Offset(4.8f, 6.33f), end = Offset(13.62f, 16.37f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 9.25f)
                curveTo(3f, 7.45f, 4.46f, 6f, 6.25f, 6f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 6f, 21f, 7.46f, 21f, 9.25f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 14f, 3f, 13.22f, 3f, 12.25f)
                verticalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB8F5FF), 0.84f to Color(0xFF7CECFF), start = Offset(12f, 11f), end = Offset(12f, 15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13f, 11f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
            }
        }.build()
        return _Briefcase24!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase24: ImageVector? = null
