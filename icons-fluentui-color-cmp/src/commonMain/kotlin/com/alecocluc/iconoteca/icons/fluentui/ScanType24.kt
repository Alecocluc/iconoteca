package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ScanType24: ImageVector
    get() {
        if (_ScanType24 != null) {
            return _ScanType24!!
        }
        _ScanType24 = ImageVector.Builder(
            name = "ScanType24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF212121)),
            ) {
                moveTo(6.75f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(13f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineTo(11f)
                verticalLineTo(9f)
                horizontalLineTo(8.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(8f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 0.54f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(5.82f, 5.75f), end = Offset(16.47f, 18.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(9f)
                horizontalLineTo(13f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.25f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineTo(11f)
                verticalLineTo(9f)
                horizontalLineTo(8.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(8f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0.02f to Color(0xFF3DCBFF), 1f to Color(0xFF0094F0), start = Offset(1.21f, 0.33f), end = Offset(16.89f, 25.66f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(4.5f)
                close()
                moveTo(15f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 22f, 4.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(3f, 15f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 19.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(18f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _ScanType24!!
    }

@Suppress("ObjectPropertyName")
private var _ScanType24: ImageVector? = null
