package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafTwo48: ImageVector
    get() {
        if (_LeafTwo48 != null) {
            return _LeafTwo48!!
        }
        _LeafTwo48 = ImageVector.Builder(
            name = "LeafTwo48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 6f)
                arcToRelative(12.5f, 12.5f, 0f, false, true, 11.35f, 7.26f)
                curveToRelative(0.86f, -0.17f, 1.74f, -0.26f, 2.65f, -0.26f)
                horizontalLineToRelative(9.25f)
                curveTo(42.1f, 13f, 44f, 14.9f, 44f, 17.25f)
                verticalLineToRelative(9.25f)
                arcToRelative(13.5f, 13.5f, 0f, false, true, -22.12f, 10.39f)
                lineToRelative(-4.75f, 4.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.76f)
                lineToRelative(4.74f, -4.75f)
                arcToRelative(13.48f, 13.48f, 0f, false, true, -2.36f, -4.18f)
                arcTo(12.5f, 12.5f, 0f, false, true, 4f, 18.5f)
                verticalLineToRelative(-8.25f)
                curveTo(4f, 7.9f, 5.9f, 6f, 8.25f, 6f)
                horizontalLineToRelative(8.25f)
                close()
                moveToRelative(7.16f, 29.11f)
                arcTo(11f, 11f, 0f, false, false, 41.5f, 26.5f)
                verticalLineToRelative(-9.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(30.5f)
                arcToRelative(11f, 11f, 0f, false, false, -8.61f, 17.84f)
                lineToRelative(8.98f, -8.98f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.77f, 1.77f)
                lineToRelative(-8.98f, 8.98f)
                close()
                moveTo(16.5f, 28.5f)
                curveToRelative(0.22f, 0f, 0.43f, 0f, 0.64f, -0.02f)
                arcToRelative(13.62f, 13.62f, 0f, false, true, 0.75f, -6.82f)
                lineToRelative(-6.52f, -6.53f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, -1.77f)
                lineToRelative(5.95f, 5.94f)
                arcTo(13.55f, 13.55f, 0f, false, true, 25.43f, 14f)
                arcTo(10f, 10f, 0f, false, false, 16.5f, 8.5f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(8.25f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, 10f)
                close()
            }
        }.build()
        return _LeafTwo48!!
    }

@Suppress("ObjectPropertyName")
private var _LeafTwo48: ImageVector? = null
