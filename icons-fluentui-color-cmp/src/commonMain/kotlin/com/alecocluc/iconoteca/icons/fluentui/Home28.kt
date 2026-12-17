package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Home28: ImageVector
    get() {
        if (_Home28 != null) {
            return _Home28!!
        }
        _Home28 = ImageVector.Builder(
            name = "Home28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF944600), 1f to Color(0xFFCD8E02), start = Offset(14f, 15f), end = Offset(7.59f, 26.4f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 15f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(-8f)
                verticalLineTo(15f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFD394), 1f to Color(0xFFFFB357), start = Offset(5.91f, 2.98f), end = Offset(26.29f, 18.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.4f, 4.5f)
                curveToRelative(-0.81f, -0.66f, -1.99f, -0.66f, -2.8f, 0f)
                lineTo(4.83f, 10.7f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 12.47f)
                verticalLineToRelative(10.28f)
                curveTo(4f, 23.99f, 5f, 25f, 6.25f, 25f)
                horizontalLineTo(11f)
                verticalLineToRelative(-7.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(25f)
                horizontalLineToRelative(4.75f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(12.47f)
                curveToRelative(0f, -0.68f, -0.31f, -1.33f, -0.84f, -1.76f)
                lineTo(15.4f, 4.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = Brush.linearGradient(0f to Color(0xFFFF921F), 1f to Color(0xFFEB4824), start = Offset(10.2f, 0.42f), end = Offset(14.69f, 13.55f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(14f, 5.71f)
                lineToRelative(-9.71f, 7.87f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.58f, -1.94f)
                lineTo(12.9f, 3.39f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.2f, 0f)
                lineToRelative(10.19f, 8.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.58f, 1.94f)
                lineTo(14f, 5.7f)
                close()
            }
        }.build()
        return _Home28!!
    }

@Suppress("ObjectPropertyName")
private var _Home28: ImageVector? = null
