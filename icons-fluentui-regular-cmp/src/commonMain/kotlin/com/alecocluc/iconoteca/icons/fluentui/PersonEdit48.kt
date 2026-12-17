package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonEdit48: ImageVector
    get() {
        if (_PersonEdit48 != null) {
            return _PersonEdit48!!
        }
        _PersonEdit48 = ImageVector.Builder(
            name = "PersonEdit48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveToRelative(-7.5f, 10f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -15f, 0f)
                close()
                moveToRelative(-4.25f, 14f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveTo(13.85f, 43.16f, 17.78f, 44f, 22f, 44f)
                curveToRelative(0f, -0.33f, 0.04f, -0.66f, 0.13f, -1f)
                lineToRelative(0.39f, -1.5f)
                horizontalLineTo(22f)
                curveToRelative(-3.93f, 0f, -7.37f, -0.79f, -9.78f, -2.26f)
                curveTo(9.86f, 37.81f, 8.5f, 35.74f, 8.5f, 33f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(20.9f)
                lineTo(33.6f, 28f)
                horizontalLineTo(10.25f)
                close()
                moveToRelative(34.58f, -2.83f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -5.65f, 0.02f)
                lineToRelative(-13.5f, 13.72f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 1.35f)
                lineToRelative(-0.83f, 3.24f)
                arcToRelative(2f, 2f, 0f, false, false, 2.43f, 2.44f)
                lineToRelative(3.24f, -0.84f)
                arcToRelative(3f, 3f, 0f, false, false, 1.35f, -0.77f)
                lineTo(44.8f, 30.82f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, 0.02f, -5.65f)
                close()
            }
        }.build()
        return _PersonEdit48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonEdit48: ImageVector? = null
