package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DocumentFolder24: ImageVector
    get() {
        if (_DocumentFolder24 != null) {
            return _DocumentFolder24!!
        }
        _DocumentFolder24 = ImageVector.Builder(
            name = "DocumentFolder24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFBB45EA), 1f to Color(0xFF9C6CFE), start = Offset(21.8f, 19.5f), end = Offset(23.64f, 5.77f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 6.25f)
                curveTo(8f, 5.01f, 9f, 4f, 10.25f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(9.01f, 17f, 8f, 16f, 8f, 14.75f)
                verticalLineToRelative(-8.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.34f to Color(0x005750E2), 1f to Color(0xFF5750E2), start = Offset(20f, 8.5f), end = Offset(17f, 8.5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8f, 6.25f)
                curveTo(8f, 5.01f, 9f, 4f, 10.25f, 4f)
                horizontalLineToRelative(7.5f)
                curveTo(18.99f, 4f, 20f, 5f, 20f, 6.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(9.01f, 17f, 8f, 16f, 8f, 14.75f)
                verticalLineToRelative(-8.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.23f to Color(0xFF2764E7), 0.68f to Color(0xFF5CD1FF), 1f to Color(0xFF6CE0FF), center = Offset(8.05f, 14f), radius = 14.4655f, tileMode = TileMode.Clamp),
            ) {
                moveTo(4f, 4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(9f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9f)
                curveTo(5.01f, 17f, 4f, 16f, 4f, 14.75f)
                verticalLineTo(4.25f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.24f to Color(0xFFFFD638), 0.64f to Color(0xFFFAB500), 0.99f to Color(0xFFCA6407), start = Offset(6.86f, 8f), end = Offset(6.86f, 27.09f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 8f)
                curveTo(4.01f, 8f, 3f, 9f, 3f, 10.25f)
                verticalLineToRelative(8.5f)
                curveTo(3f, 20.55f, 4.46f, 22f, 6.25f, 22f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(15.9f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.09f, -0.55f, -0.24f)
                lineToRelative(-5.6f, -6.04f)
                arcTo(2.25f, 2.25f, 0f, false, false, 8.1f, 8f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _DocumentFolder24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder24: ImageVector? = null
