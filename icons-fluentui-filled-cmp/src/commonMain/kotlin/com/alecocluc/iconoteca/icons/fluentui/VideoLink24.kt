package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoLink24: ImageVector
    get() {
        if (_VideoLink24 != null) {
            return _VideoLink24!!
        }
        _VideoLink24 = ImageVector.Builder(
            name = "VideoLink24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.25f)
                curveTo(3f, 5.45f, 4.46f, 4f, 6.25f, 4f)
                horizontalLineToRelative(6.5f)
                curveTo(14.55f, 4f, 16f, 5.46f, 16f, 7.25f)
                verticalLineToRelative(7.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.06f, 3.24f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8.25f, 14f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.62f, 0f, -1.2f, 0.12f, -1.75f, 0.33f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(17f, 14.44f)
                verticalLineTo(7.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
                moveTo(12f, 18.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 8.25f, 15f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(0.15f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.15f, 4.5f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                verticalLineToRelative(-0.01f)
                horizontalLineToRelative(0.2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 12f, 18.74f)
                close()
                moveToRelative(-6.5f, -3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-0.2f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0.2f, 7.5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                horizontalLineTo(4.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0.15f, -4.5f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
                moveToRelative(3.5f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                horizontalLineToRelative(3.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                close()
            }
        }.build()
        return _VideoLink24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoLink24: ImageVector? = null
