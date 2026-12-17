package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Home32: ImageVector
    get() {
        if (_Home32 != null) {
            return _Home32!!
        }
        _Home32 = ImageVector.Builder(
            name = "Home32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), start = Offset(16f, 17f), end = Offset(8.48f, 30.94f), tileMode = TileMode.Clamp),
            ) {
                moveTo(11f, 17f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(12f)
                horizontalLineTo(11f)
                verticalLineTo(17f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFD394), 1f to Color(0xFFFFB357), start = Offset(5.48f, 2.26f), end = Offset(30.6f, 23.07f), tileMode = TileMode.Clamp),
            ) {
                moveTo(13.9f, 4.28f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 4.2f, 0f)
                lineToRelative(9.75f, 8.28f)
                arcTo(3.25f, 3.25f, 0f, false, true, 29f, 15.04f)
                verticalLineTo(26.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(20f)
                verticalLineToRelative(-9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(9f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 26.5f)
                verticalLineTo(15.04f)
                curveToRelative(0f, -0.95f, 0.42f, -1.86f, 1.15f, -2.48f)
                lineToRelative(9.75f, -8.28f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(11.15f, -1.38f), end = Offset(17.15f, 15.73f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.96f, 5.31f)
                lineTo(3.45f, 15.51f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.9f, -2.33f)
                lineTo(14.72f, 2.45f)
                arcToRelative(2f, 2f, 0f, false, true, 2.6f, 0.06f)
                lineTo(30.5f, 13.6f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2f, 2.23f)
                lineTo(15.96f, 5.31f)
                close()
            }
        }.build()
        return _Home32!!
    }

@Suppress("ObjectPropertyName")
private var _Home32: ImageVector? = null
