package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentMultiple24: ImageVector
    get() {
        if (_DocumentMultiple24 != null) {
            return _DocumentMultiple24!!
        }
        _DocumentMultiple24 = ImageVector.Builder(
            name = "DocumentMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.25f)
                curveTo(4f, 3.01f, 5f, 2f, 6.25f, 2f)
                horizontalLineToRelative(4.38f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.6f, 0.66f)
                lineToRelative(4.61f, 4.62f)
                curveToRelative(0.42f, 0.42f, 0.66f, 1f, 0.66f, 1.59f)
                verticalLineToRelative(8.38f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-13f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(9f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1.01f, -2.25f, -2.25f)
                verticalLineTo(3.5f)
                horizontalLineTo(6.25f)
                close()
                moveTo(12f, 4.56f)
                verticalLineToRelative(2.19f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(2.19f)
                lineTo(12f, 4.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.63f, 20.5f)
                curveToRelative(0.3f, 0.87f, 1.14f, 1.5f, 2.12f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcTo(4.75f, 4.75f, 0f, false, false, 20f, 17.25f)
                verticalLineToRelative(-5.88f)
                curveToRelative(0f, -0.6f, -0.24f, -1.17f, -0.66f, -1.6f)
                lineToRelative(-0.84f, -0.83f)
                verticalLineToRelative(8.31f)
                curveToRelative(0f, 1.8f, -1.45f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.63f)
                close()
            }
        }.build()
        return _DocumentMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentMultiple24: ImageVector? = null
