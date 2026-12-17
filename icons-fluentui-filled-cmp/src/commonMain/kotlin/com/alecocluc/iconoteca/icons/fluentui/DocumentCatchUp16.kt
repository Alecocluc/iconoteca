package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentCatchUp16: ImageVector
    get() {
        if (_DocumentCatchUp16 != null) {
            return _DocumentCatchUp16!!
        }
        _DocumentCatchUp16 = ImageVector.Builder(
            name = "DocumentCatchUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                verticalLineToRelative(3.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 13.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.44f, 0f, 0.85f, -0.2f, 1.13f, -0.51f)
                lineToRelative(0.43f, 1.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.64f, 0.47f)
                lineTo(9.75f, 11f)
                horizontalLineToRelative(0.75f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(9f)
                curveToRelative(-0.33f, 0f, -0.64f, 0.1f, -0.9f, 0.3f)
                lineToRelative(-0.66f, -2.23f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.78f, -0.24f)
                lineTo(3.57f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(2.5f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(9f, 1.25f)
                close()
                moveToRelative(-2.52f, 5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.93f, -0.07f)
                lineTo(4.2f, 9f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(0.93f, -1.87f)
                lineToRelative(1.14f, 3.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.88f, 0.15f)
                lineTo(9.25f, 10f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, 0.2f)
                lineToRelative(-0.9f, 1.2f)
                lineToRelative(-1.22f, -4.04f)
                close()
            }
        }.build()
        return _DocumentCatchUp16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCatchUp16: ImageVector? = null
