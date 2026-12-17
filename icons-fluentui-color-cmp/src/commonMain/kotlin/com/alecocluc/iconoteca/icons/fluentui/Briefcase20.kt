package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Briefcase20: ImageVector
    get() {
        if (_Briefcase20 != null) {
            return _Briefcase20!!
        }
        _Briefcase20 = ImageVector.Builder(
            name = "Briefcase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF163697), start = Offset(6.73f, 2.45f), end = Offset(8.31f, 7.22f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11.25f, 2f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(5f)
                lineToRelative(-3f, 1.5f)
                lineTo(7f, 5f)
                verticalLineTo(3.75f)
                curveTo(7f, 2.78f, 7.78f, 2f, 8.75f, 2f)
                horizontalLineToRelative(2.5f)
                close()
                moveToRelative(-2.5f, 1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(3.5f, 9.5f), end = Offset(8.32f, 23.89f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 8f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.24f to Color(0xFF194694), 0.75f to Color(0x00367AF2), center = Offset(10f, 8f), radius = 8f, tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 8f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF80F1E6), 0.55f to Color(0xFF40C4F5), 1f to Color(0xFF00A2FA), start = Offset(4.4f, 5.25f), end = Offset(10.98f, 13.02f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 5f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 7.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-11f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 9.5f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB8F5FF), 0.84f to Color(0xFF7CECFF), start = Offset(10f, 9f), end = Offset(10f, 11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10.5f, 9f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2.01f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _Briefcase20!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase20: ImageVector? = null
