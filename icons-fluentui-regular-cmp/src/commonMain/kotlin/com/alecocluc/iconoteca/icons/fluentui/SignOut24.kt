package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SignOut24: ImageVector
    get() {
        if (_SignOut24 != null) {
            return _SignOut24!!
        }
        _SignOut24 = ImageVector.Builder(
            name = "SignOut24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 11.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveTo(12f, 4.35f)
                verticalLineTo(11f)
                horizontalLineToRelative(7.44f)
                lineToRelative(-1.72f, -1.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.07f, -0.98f)
                lineToRelative(0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.98f, -0.07f)
                lineToRelative(0.08f, 0.07f)
                lineToRelative(3f, 3f)
                curveToRelative(0.26f, 0.26f, 0.29f, 0.68f, 0.07f, 0.97f)
                lineToRelative(-0.07f, 0.09f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, -0.97f)
                lineToRelative(0.07f, -0.09f)
                lineToRelative(1.71f, -1.72f)
                horizontalLineTo(12f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.47f, -0.42f, 0.82f, -0.88f, 0.74f)
                lineToRelative(-8.5f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.62f, -0.74f)
                verticalLineToRelative(-12f)
                curveToRelative(0f, -0.37f, 0.27f, -0.68f, 0.63f, -0.74f)
                lineToRelative(8.5f, -1.4f)
                curveToRelative(0.46f, -0.07f, 0.87f, 0.28f, 0.87f, 0.74f)
                close()
                moveToRelative(-1.5f, 0.89f)
                lineToRelative(-7f, 1.15f)
                verticalLineToRelative(10.73f)
                lineToRelative(7f, 1.24f)
                verticalLineTo(5.24f)
                close()
                moveTo(13f, 18.5f)
                horizontalLineToRelative(0.87f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.65f, -0.75f)
                lineToRelative(-0.01f, -4.25f)
                horizontalLineTo(13f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(0f, -8.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.37f, 0f, 0.69f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                lineTo(14.5f, 10f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _SignOut24!!
    }

@Suppress("ObjectPropertyName")
private var _SignOut24: ImageVector? = null
