package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageBorder24: ImageVector
    get() {
        if (_ImageBorder24 != null) {
            return _ImageBorder24!!
        }
        _ImageBorder24 = ImageVector.Builder(
            name = "ImageBorder24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.4f, 12.66f)
                lineTo(8f, 15.06f)
                verticalLineTo(8f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(7.07f)
                lineToRelative(-2.4f, -2.41f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.2f, 0f)
                close()
                moveTo(14f, 9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-1.47f, 4.72f)
                lineTo(14.81f, 16f)
                horizontalLineTo(9.2f)
                lineToRelative(2.28f, -2.28f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(4.25f, 0.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9.5f)
                close()
            }
        }.build()
        return _ImageBorder24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageBorder24: ImageVector? = null
