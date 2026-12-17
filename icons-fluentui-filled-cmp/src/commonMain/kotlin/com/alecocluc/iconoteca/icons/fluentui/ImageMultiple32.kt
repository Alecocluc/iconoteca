package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageMultiple32: ImageVector
    get() {
        if (_ImageMultiple32 != null) {
            return _ImageMultiple32!!
        }
        _ImageMultiple32 = ImageVector.Builder(
            name = "ImageMultiple32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 0.75f, 0.2f, 1.44f, 0.56f, 2.04f)
                lineToRelative(8.83f, -8.4f)
                curveToRelative(0.9f, -0.85f, 2.32f, -0.85f, 3.22f, 0f)
                lineToRelative(8.83f, 8.4f)
                curveToRelative(0.36f, -0.6f, 0.56f, -1.3f, 0.56f, -2.04f)
                verticalLineTo(7f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(7f)
                close()
                moveToRelative(16.02f, 21.45f)
                lineToRelative(-8.79f, -8.35f)
                arcToRelative(0.33f, 0.33f, 0f, false, false, -0.46f, 0f)
                lineToRelative(-8.8f, 8.35f)
                curveToRelative(0.6f, 0.35f, 1.3f, 0.55f, 2.03f, 0.55f)
                horizontalLineToRelative(14f)
                curveToRelative(0.74f, 0f, 1.43f, -0.2f, 2.02f, -0.55f)
                close()
                moveTo(20f, 10.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(-9.5f, 18f)
                arcToRelative(4f, 4f, 0f, false, true, -3.46f, -2f)
                horizontalLineTo(21f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.5f, -5.5f)
                verticalLineTo(7.04f)
                arcToRelative(4f, 4f, 0f, false, true, 2f, 3.46f)
                verticalLineTo(21f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -7.5f, 7.5f)
                horizontalLineTo(10.5f)
                close()
            }
        }.build()
        return _ImageMultiple32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageMultiple32: ImageVector? = null
