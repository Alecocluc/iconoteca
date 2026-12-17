package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RealEstate20: ImageVector
    get() {
        if (_RealEstate20 != null) {
            return _RealEstate20!!
        }
        _RealEstate20 = ImageVector.Builder(
            name = "RealEstate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.91f, 3f)
                horizontalLineTo(16.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.5f, 2.92f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7f)
                curveToRelative(-0.77f, 0f, -1.47f, -0.29f, -2f, -0.76f)
                verticalLineToRelative(2.01f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(3.5f)
                close()
                moveTo(16f, 13f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveTo(4f, 5f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(1f)
                verticalLineTo(5f)
                close()
                moveToRelative(3.5f, 4.95f)
                verticalLineToRelative(2.56f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.27f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(9.95f)
                arcToRelative(1f, 1f, 0f, false, false, -0.34f, -0.74f)
                lineToRelative(-2.33f, -2.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineTo(7.84f, 9.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.34f, 0.74f)
                close()
            }
        }.build()
        return _RealEstate20!!
    }

@Suppress("ObjectPropertyName")
private var _RealEstate20: ImageVector? = null
