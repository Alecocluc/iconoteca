package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Briefcase32: ImageVector
    get() {
        if (_Briefcase32 != null) {
            return _Briefcase32!!
        }
        _Briefcase32 = ImageVector.Builder(
            name = "Briefcase32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF163697), start = Offset(9.22f, 3.75f), end = Offset(11.41f, 12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(0.31f)
                lineTo(16f, 10.5f)
                lineTo(9.79f, 8f)
                horizontalLineTo(10f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(-6f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(3.93f, 16.63f), end = Offset(11.97f, 42.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 14f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 23.5f)
                verticalLineTo(14f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.34f to Color(0xFF194694), 0.75f to Color(0x00367AF2), center = Offset(16f, 14f), radius = 14f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 14f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(9.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 23.5f)
                verticalLineTo(14f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF80F1E6), 0.55f to Color(0xFF40C4F5), 1f to Color(0xFF00A2FA), start = Offset(5.6f, 8.46f), end = Offset(17.64f, 22.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 12.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 8f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineTo(16f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-3.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB8F5FF), 0.84f to Color(0xFF7CECFF), start = Offset(16f, 15f), end = Offset(16f, 21f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.5f, 15f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
            }
        }.build()
        return _Briefcase32!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase32: ImageVector? = null
