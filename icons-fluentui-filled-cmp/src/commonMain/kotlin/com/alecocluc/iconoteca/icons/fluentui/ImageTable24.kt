package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageTable24: ImageVector
    get() {
        if (_ImageTable24 != null) {
            return _ImageTable24!!
        }
        _ImageTable24 = ImageVector.Builder(
            name = "ImageTable24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                horizontalLineToRelative(0.25f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                close()
                moveTo(3f, 16f)
                verticalLineTo(8f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(13f, -9.5f)
                horizontalLineTo(8f)
                verticalLineTo(3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(3.5f)
                close()
                moveToRelative(1.5f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.25f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(8f)
                close()
                moveToRelative(0f, 9.5f)
                horizontalLineTo(21f)
                verticalLineToRelative(0.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(-1.5f, 0f)
                verticalLineTo(21f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(-9.5f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(-0.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-0.25f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(8f, 15.07f)
                lineToRelative(2.4f, -2.41f)
                curveToRelative(0.89f, -0.88f, 2.31f, -0.88f, 3.2f, 0f)
                lineToRelative(2.4f, 2.4f)
                verticalLineTo(8f)
                horizontalLineTo(8f)
                verticalLineToRelative(7.07f)
                close()
                moveTo(14f, 9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.81f, 7f)
                lineToRelative(-2.28f, -2.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineTo(9.19f, 16f)
                horizontalLineToRelative(5.62f)
                close()
            }
        }.build()
        return _ImageTable24!!
    }

@Suppress("ObjectPropertyName")
private var _ImageTable24: ImageVector? = null
