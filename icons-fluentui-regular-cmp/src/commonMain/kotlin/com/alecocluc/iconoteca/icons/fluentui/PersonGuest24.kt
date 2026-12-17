package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonGuest24: ImageVector
    get() {
        if (_PersonGuest24 != null) {
            return _PersonGuest24!!
        }
        _PersonGuest24 = ImageVector.Builder(
            name = "PersonGuest24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, -2.5f)
                verticalLineToRelative(-6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, -2.5f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-7.46f, 2f)
                curveToRelative(-0.03f, 0.16f, -0.04f, 0.33f, -0.04f, 0.5f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveTo(5.3f, 19.76f, 7.26f, 20.5f, 10f, 20.5f)
                curveToRelative(1.13f, 0f, 2.13f, -0.13f, 3f, -0.38f)
                verticalLineToRelative(0.38f)
                curveToRelative(0f, 0.4f, 0.07f, 0.77f, 0.19f, 1.13f)
                curveToRelative(-0.96f, 0.25f, -2.02f, 0.37f, -3.19f, 0.37f)
                curveToRelative(-3.15f, 0f, -5.53f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(2f, 15f, 3.01f, 14f, 4.25f, 14f)
                horizontalLineToRelative(8.79f)
                close()
                moveTo(17f, 14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonGuest24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonGuest24: ImageVector? = null
