package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeart20: ImageVector
    get() {
        if (_DocumentHeart20 != null) {
            return _DocumentHeart20!!
        }
        _DocumentHeart20 = ImageVector.Builder(
            name = "DocumentHeart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                verticalLineTo(2f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineTo(9f)
                curveToRelative(0.7f, 0.03f, 1.4f, 0.25f, 2f, 0.66f)
                arcToRelative(3.85f, 3.85f, 0f, false, true, 4.88f, 5.91f)
                lineTo(8.45f, 18f)
                horizontalLineToRelative(6.05f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10f, 6.5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineTo(2.25f)
                lineTo(15.75f, 7f)
                horizontalLineTo(11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(-4.86f, 4.33f)
                arcToRelative(2.85f, 2.85f, 0f, true, true, 4.03f, 4.04f)
                lineToRelative(-3.82f, 3.81f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineToRelative(-3.82f, -3.81f)
                arcToRelative(2.85f, 2.85f, 0f, true, true, 4.03f, -4.04f)
                lineToRelative(0.14f, 0.14f)
                lineToRelative(0.14f, -0.14f)
                close()
                moveToRelative(4.03f, 4.04f)
                lineToRelative(-0.36f, -0.36f)
                close()
            }
        }.build()
        return _DocumentHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeart20: ImageVector? = null
