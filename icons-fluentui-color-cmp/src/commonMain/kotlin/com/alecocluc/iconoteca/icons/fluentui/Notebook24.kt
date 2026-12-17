package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Notebook24: ImageVector
    get() {
        if (_Notebook24 != null) {
            return _Notebook24!!
        }
        _Notebook24 = ImageVector.Builder(
            name = "Notebook24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF2052CB), start = Offset(18.5f, 0.5f), end = Offset(27.05f, 20.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18.5f, 15f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                horizontalLineTo(18.5f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.75f)
                horizontalLineToRelative(-1.75f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                horizontalLineTo(18.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.75f)
                horizontalLineToRelative(-1.75f)
                close()
                moveToRelative(0f, -4f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.65f, 0.74f)
                horizontalLineTo(18.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.75f)
                horizontalLineToRelative(-1.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE587F2), 1f to Color(0xFF816CDE), start = Offset(2.13f, 2f), end = Offset(1.01f, 24.38f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16.75f, 2f)
                curveTo(17.99f, 2f, 19f, 3f, 19f, 4.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(10.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(10.8707f, 0.7499f), radius = 22.9007f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(16.75f, 2f)
                curveTo(17.99f, 2f, 19f, 3f, 19f, 4.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 22f, 4f, 21f, 4f, 19.75f)
                verticalLineTo(4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(10.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDD3FF), 1f to Color(0xFFF3D8FF), start = Offset(8.69f, 5f), end = Offset(17.13f, 10.13f), tileMode = TileMode.Clamp),
            ) {
                moveTo(15.25f, 5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-7.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 7f, 8.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _Notebook24!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook24: ImageVector? = null
