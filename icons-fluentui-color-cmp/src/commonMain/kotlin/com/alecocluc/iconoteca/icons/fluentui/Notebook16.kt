package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Notebook16: ImageVector
    get() {
        if (_Notebook16 != null) {
            return _Notebook16!!
        }
        _Notebook16 = ImageVector.Builder(
            name = "Notebook16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF2052CB), start = Offset(12.5f, -0.73f), end = Offset(18.31f, 14.43f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12.5f, 4f)
                horizontalLineToRelative(1.63f)
                curveToRelative(0.2f, 0f, 0.37f, 0.17f, 0.37f, 0.38f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.2f, -0.17f, 0.37f, -0.38f, 0.37f)
                horizontalLineTo(12.5f)
                verticalLineTo(4f)
                close()
                moveToRelative(1.63f, 3f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.63f)
                curveToRelative(0.2f, 0f, 0.37f, -0.17f, 0.37f, -0.38f)
                verticalLineTo(7.38f)
                curveToRelative(0f, -0.21f, -0.17f, -0.38f, -0.38f, -0.38f)
                close()
                moveToRelative(-1.63f, 3f)
                horizontalLineToRelative(1.63f)
                curveToRelative(0.2f, 0f, 0.37f, 0.17f, 0.37f, 0.38f)
                verticalLineToRelative(1.24f)
                curveToRelative(0f, 0.21f, -0.17f, 0.38f, -0.38f, 0.38f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(-2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE587F2), 1f to Color(0xFF816CDE), start = Offset(0.63f, 1f), end = Offset(-0.12f, 16.67f), tileMode = TileMode.Clamp),
            ) {
                moveTo(3.75f, 1f)
                curveTo(2.78f, 1f, 2f, 1.78f, 2f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(2.75f)
                curveTo(13f, 1.78f, 12.22f, 1f, 11.25f, 1f)
                horizontalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(7.0376f, 0.1203f), radius = 16.0803f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(3.75f, 1f)
                curveTo(2.78f, 1f, 2f, 1.78f, 2f, 2.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(2.75f)
                curveTo(13f, 1.78f, 12.22f, 1f, 11.25f, 1f)
                horizontalLineToRelative(-7.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDD3FF), 1f to Color(0xFFF3D8FF), start = Offset(5.31f, 3f), end = Offset(10.07f, 7.49f), tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-5.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 4f, 4.25f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _Notebook16!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook16: ImageVector? = null
