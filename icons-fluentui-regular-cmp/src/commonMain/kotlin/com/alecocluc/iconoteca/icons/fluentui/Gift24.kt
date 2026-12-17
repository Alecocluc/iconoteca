package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Gift24: ImageVector
    get() {
        if (_Gift24 != null) {
            return _Gift24!!
        }
        _Gift24 = ImageVector.Builder(
            name = "Gift24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.74f, 5f)
                horizontalLineToRelative(2.51f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.6f, -0.43f, 1.1f, -1f, 1.22f)
                verticalLineToRelative(5.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(4f, 18.75f)
                verticalLineToRelative(-5.78f)
                curveToRelative(-0.57f, -0.11f, -1f, -0.62f, -1f, -1.22f)
                verticalLineToRelative(-3.5f)
                curveTo(3f, 7.56f, 3.56f, 7f, 4.25f, 7f)
                horizontalLineToRelative(2.51f)
                arcTo(3.25f, 3.25f, 0f, false, true, 12f, 3.17f)
                curveTo(12.6f, 2.46f, 13.5f, 2f, 14.5f, 2f)
                close()
                moveToRelative(-3.25f, 11f)
                horizontalLineTo(5.5f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(4f)
                verticalLineTo(13f)
                close()
                moveToRelative(7.25f, 0f)
                horizontalLineToRelative(-5.75f)
                verticalLineToRelative(7.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(13f)
                close()
                moveToRelative(-7.25f, -4.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6.75f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(8.25f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-6.75f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(6.75f)
                close()
                moveToRelative(-5f, -8f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineTo(14.64f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.14f, -3.5f)
                close()
                moveToRelative(-5f, 0f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9.36f, 7f)
                horizontalLineTo(11.25f)
                verticalLineTo(5.1f)
                curveToRelative(-0.08f, -0.9f, -0.83f, -1.61f, -1.75f, -1.61f)
                close()
            }
        }.build()
        return _Gift24!!
    }

@Suppress("ObjectPropertyName")
private var _Gift24: ImageVector? = null
