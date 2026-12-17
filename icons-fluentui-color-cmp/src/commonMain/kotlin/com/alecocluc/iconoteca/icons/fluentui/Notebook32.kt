package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Notebook32: ImageVector
    get() {
        if (_Notebook32 != null) {
            return _Notebook32!!
        }
        _Notebook32 = ImageVector.Builder(
            name = "Notebook32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFD373FC), 1f to Color(0xFF2052CB), start = Offset(26f, -1.45f), end = Offset(40.09f, 26.11f), tileMode = TileMode.Clamp),
            ) {
                moveTo(26f, 8f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(26f)
                verticalLineTo(8f)
                close()
                moveToRelative(2.25f, 6f)
                horizontalLineTo(26f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(26f, 20f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(26f)
                verticalLineToRelative(-4f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFE587F2), 1f to Color(0xFF816CDE), start = Offset(1.13f, 2f), end = Offset(-0.31f, 33.35f), tileMode = TileMode.Clamp),
            ) {
                moveTo(7.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(4f, 28.55f, 5.46f, 30f, 7.25f, 30f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(27f, 3.45f, 25.54f, 2f, 23.75f, 2f)
                horizontalLineTo(7.25f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.5f to Color(0x00DD3CE2), 1f to Color(0xFFDD3CE2), center = Offset(14.54f, 0.25f), radius = 32.2644f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(7.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(4f, 28.55f, 5.46f, 30f, 7.25f, 30f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.25f)
                curveTo(27f, 3.45f, 25.54f, 2f, 23.75f, 2f)
                horizontalLineTo(7.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDD3FF), 1f to Color(0xFFF3D8FF), start = Offset(11.44f, 7f), end = Offset(20.88f, 15.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(10f, 7f)
                horizontalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Notebook32!!
    }

@Suppress("ObjectPropertyName")
private var _Notebook32: ImageVector? = null
