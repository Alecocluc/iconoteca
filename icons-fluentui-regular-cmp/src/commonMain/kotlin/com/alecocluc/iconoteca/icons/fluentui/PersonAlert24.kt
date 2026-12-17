package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonAlert24: ImageVector
    get() {
        if (_PersonAlert24 != null) {
            return _PersonAlert24!!
        }
        _PersonAlert24 = ImageVector.Builder(
            name = "PersonAlert24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.53f, 15.5f)
                curveToRelative(0.05f, -0.53f, 0.18f, -1.03f, 0.39f, -1.5f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(4.47f, 21.1f, 6.85f, 22f, 10f, 22f)
                curveToRelative(0.67f, 0f, 1.3f, -0.04f, 1.9f, -0.12f)
                arcTo(13.54f, 13.54f, 0f, false, true, 10f, 20.5f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.41f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.28f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(7.5f, 8.5f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(3f)
                lineToRelative(-0.95f, 0.8f)
                curveToRelative(-0.3f, 0.26f, -0.46f, 0.39f, -0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, 0.65f)
                curveToRelative(0.1f, 0.05f, 0.3f, 0.05f, 0.7f, 0.05f)
                horizontalLineToRelative(9.02f)
                curveToRelative(0.4f, 0f, 0.6f, 0f, 0.7f, -0.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.25f, -0.66f)
                curveToRelative(-0.05f, -0.1f, -0.2f, -0.23f, -0.5f, -0.49f)
                lineToRelative(-0.96f, -0.8f)
                verticalLineToRelative(-3f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveTo(19f, 22f)
                curveToRelative(-0.22f, 0.58f, -0.8f, 1f, -1.5f, 1f)
                curveToRelative(-0.69f, 0f, -1.28f, -0.42f, -1.5f, -1f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _PersonAlert24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlert24: ImageVector? = null
