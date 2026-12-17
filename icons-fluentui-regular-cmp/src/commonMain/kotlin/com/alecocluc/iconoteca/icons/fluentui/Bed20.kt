package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bed20: ImageVector
    get() {
        if (_Bed20 != null) {
            return _Bed20!!
        }
        _Bed20 = ImageVector.Builder(
            name = "Bed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 16f, 5.34f)
                verticalLineToRelative(2.71f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.28f)
                verticalLineToRelative(6.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(14f)
                horizontalLineTo(3f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, -2.45f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.34f, 3f)
                horizontalLineToRelative(7.16f)
                close()
                moveToRelative(2f, 6f)
                horizontalLineToRelative(-11f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineTo(13f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineToRelative(-0.14f)
                close()
                moveToRelative(-2f, -5f)
                horizontalLineToRelative(-7f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineToRelative(-0.14f)
                close()
            }
        }.build()
        return _Bed20!!
    }

@Suppress("ObjectPropertyName")
private var _Bed20: ImageVector? = null
