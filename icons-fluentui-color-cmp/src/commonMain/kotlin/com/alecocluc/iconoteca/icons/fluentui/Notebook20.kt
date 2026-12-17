package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Notebook20: ImageVector
    get() {
        if (_Notebook20 != null) {
            return _Notebook20!!
        }
        _Notebook20 = ImageVector.Builder(
            name = "Notebook20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF2052CB), start = Offset(14.5f, -2.5f), end = Offset(23.05f, 17.79f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14.5f, 4f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(4f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-3f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE587F2), 1f to Color(0xFF816CDE), start = Offset(1.5f, 2f), end = Offset(0.6f, 19.91f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(8.4971f, 1.0021f), radius = 18.3207f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(5f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDD3FF), 1f to Color(0xFFF3D8FF), start = Offset(6.5f, 5f), end = Offset(11.25f, 10.12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Notebook20!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook20: ImageVector? = null
