package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Person24: ImageVector
    get() {
        if (_Person24 != null) {
            return _Person24!!
        }
        _Person24 = ImageVector.Builder(
            name = "Person24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.57f)
                curveToRelative(0f, 0.9f, -0.32f, 1.76f, -0.9f, 2.44f)
                curveTo(17.53f, 21.1f, 15.15f, 22f, 12f, 22f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(4f, 15f, 5.01f, 14f, 6.25f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(7.3f, 19.76f, 9.26f, 20.5f, 12f, 20.5f)
                curveToRelative(2.74f, 0f, 4.7f, -0.74f, 5.96f, -2.21f)
                curveToRelative(0.35f, -0.41f, 0.54f, -0.93f, 0.54f, -1.47f)
                verticalLineToRelative(-0.57f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _Person24!!
    }

@Suppress("ObjectPropertyName")
private var _Person24: ImageVector? = null
