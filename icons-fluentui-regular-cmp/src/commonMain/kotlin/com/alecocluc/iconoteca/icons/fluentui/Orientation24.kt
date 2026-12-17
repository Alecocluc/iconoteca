package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Orientation24: ImageVector
    get() {
        if (_Orientation24 != null) {
            return _Orientation24!!
        }
        _Orientation24 = ImageVector.Builder(
            name = "Orientation24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(3.5f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(3.9f, 11f)
                arcTo(1.9f, 1.9f, 0f, false, false, 2f, 12.9f)
                verticalLineToRelative(5.2f)
                curveToRelative(0f, 1.05f, 0.85f, 1.9f, 1.9f, 1.9f)
                horizontalLineToRelative(10.2f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, 1.9f, -1.9f)
                verticalLineToRelative(-5.2f)
                arcToRelative(1.9f, 1.9f, 0f, false, false, -1.9f, -1.9f)
                horizontalLineToRelative(-1.85f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(3.9f)
                close()
                moveToRelative(-0.4f, 1.9f)
                curveToRelative(0f, -0.22f, 0.18f, -0.4f, 0.4f, -0.4f)
                horizontalLineToRelative(10.2f)
                curveToRelative(0.22f, 0f, 0.4f, 0.18f, 0.4f, 0.4f)
                verticalLineToRelative(5.2f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.4f, 0.4f)
                horizontalLineTo(3.9f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.4f, -0.4f)
                verticalLineToRelative(-5.2f)
                close()
                moveToRelative(0.25f, -7.4f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 4.78f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(7.75f, 0.25f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(17f, 16.08f)
                curveToRelative(0f, 0.48f, 0.42f, 0.87f, 0.89f, 0.74f)
                arcTo(5.5f, 5.5f, 0f, false, false, 17.5f, 6.1f)
                lineToRelative(0.3f, -0.35f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.13f, -0.98f)
                lineToRelative(-1.5f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 0.98f)
                lineToRelative(1.5f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.14f, -0.98f)
                lineToRelative(-0.6f, -0.7f)
                arcToRelative(4f, 4f, 0f, false, true, 0.37f, 7.79f)
                curveToRelative(-0.33f, 0.1f, -0.59f, 0.38f, -0.59f, 0.73f)
                close()
            }
        }.build()
        return _Orientation24!!
    }

@Suppress("ObjectPropertyName")
private var _Orientation24: ImageVector? = null
