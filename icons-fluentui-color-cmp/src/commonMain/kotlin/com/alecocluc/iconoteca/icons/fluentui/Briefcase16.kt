package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Briefcase16: ImageVector
    get() {
        if (_Briefcase16 != null) {
            return _Briefcase16!!
        }
        _Briefcase16 = ImageVector.Builder(
            name = "Briefcase16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(2.43f, 8.31f), end = Offset(6.72f, 20.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF194694), 0.75f to Color(0x00367AF2), center = Offset(8f, 7f), radius = 7f, tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF163697), start = Offset(2.2f, 2.35f), end = Offset(2.79f, 6.39f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9.5f, 2f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.5f, 0f, 0.97f, 0.19f, 1.32f, 0.5f)
                horizontalLineTo(2.68f)
                curveTo(3.03f, 5.19f, 3.5f, 5f, 4f, 5f)
                horizontalLineToRelative(1f)
                verticalLineTo(3.5f)
                curveTo(5f, 2.67f, 5.67f, 2f, 6.5f, 2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-3f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF80F1E6), 0.55f to Color(0xFF40C4F5), 1f to Color(0xFF00A2FA), start = Offset(3.2f, 5.21f), end = Offset(8.66f, 11.83f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2f, 7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 8.5f)
                verticalLineTo(7f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB8F5FF), 0.84f to Color(0xFF7CECFF), start = Offset(8f, 7.5f), end = Offset(8f, 9.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.5f, 7.5f)
                horizontalLineToRelative(-1f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 8f)
                verticalLineToRelative(2.01f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Briefcase16!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase16: ImageVector? = null
