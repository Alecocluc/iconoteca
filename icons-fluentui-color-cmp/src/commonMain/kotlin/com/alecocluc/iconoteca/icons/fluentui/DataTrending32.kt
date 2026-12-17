package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataTrending32: ImageVector
    get() {
        if (_DataTrending32 != null) {
            return _DataTrending32!!
        }
        _DataTrending32 = ImageVector.Builder(
            name = "DataTrending32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 0.45f to Color(0xFF9C6CFE), 0.96f to Color(0xFFE656EB), start = Offset(5.35f, 19.25f), end = Offset(34.39f, 7.69f), tileMode = TileMode.Clamp),
            ) {
                moveTo(19f, 7.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(7f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(7f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                verticalLineToRelative(-3.98f)
                lineToRelative(-6.62f, 6.61f)
                curveToRelative(-0.48f, 0.5f, -1.28f, 0.5f, -1.76f, 0f)
                lineToRelative(-3.12f, -3.11f)
                lineToRelative(-5.37f, 5.36f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(6.25f, -6.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(3.12f, 3.11f)
                lineTo(24.23f, 9f)
                horizontalLineToRelative(-3.98f)
                curveTo(19.55f, 9f, 19f, 8.44f, 19f, 7.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(26.56f, 4.63f), end = Offset(3.81f, 38.51f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(20.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineTo(28f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _DataTrending32!!
    }

@Suppress("ObjectPropertyName")
private var _DataTrending32: ImageVector? = null
