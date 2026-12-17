package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoard24: ImageVector
    get() {
        if (_PersonBoard24 != null) {
            return _PersonBoard24!!
        }
        _PersonBoard24 = ImageVector.Builder(
            name = "PersonBoard24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(8.5f)
                curveTo(3f, 16.55f, 4.46f, 18f, 6.25f, 18f)
                horizontalLineToRelative(8.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-8.5f)
                curveTo(18f, 4.45f, 16.54f, 3f, 14.75f, 3f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(6.5f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, -4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 4.5f, 0f)
                close()
                moveToRelative(0.75f, 3.25f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.5f, -0.09f, 0.86f, -0.25f, 1.16f)
                curveToRelative(-0.17f, 0.3f, -0.43f, 0.56f, -0.82f, 0.83f)
                curveToRelative(-0.73f, 0.5f, -1.86f, 0.76f, -3.43f, 0.76f)
                arcToRelative(6.12f, 6.12f, 0f, false, true, -3.24f, -0.76f)
                arcToRelative(3.1f, 3.1f, 0f, false, true, -0.94f, -0.83f)
                curveToRelative(-0.2f, -0.3f, -0.32f, -0.66f, -0.32f, -1.16f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(6f)
                close()
                moveTo(6.01f, 19f)
                curveToRelative(0.58f, 0.9f, 1.59f, 1.5f, 2.74f, 1.5f)
                horizontalLineToRelative(6.5f)
                curveToRelative(2.9f, 0f, 5.25f, -2.35f, 5.25f, -5.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineToRelative(9.24f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.25f, 19f)
                horizontalLineTo(6.01f)
                close()
            }
        }.build()
        return _PersonBoard24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard24: ImageVector? = null
