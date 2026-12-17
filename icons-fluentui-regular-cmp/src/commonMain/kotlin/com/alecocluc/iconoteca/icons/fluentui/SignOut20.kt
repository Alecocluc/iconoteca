package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SignOut20: ImageVector
    get() {
        if (_SignOut20 != null) {
            return _SignOut20!!
        }
        _SignOut20 = ImageVector.Builder(
            name = "SignOut20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 11.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(11f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.58f, -0.5f)
                lineToRelative(-7f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.42f, 0.49f)
                verticalLineToRelative(10.86f)
                curveToRelative(0f, 0.25f, 0.18f, 0.46f, 0.42f, 0.5f)
                lineToRelative(7f, 1.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.58f, -0.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(5.17f)
                lineToRelative(-1f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.66f, 0.76f)
                lineToRelative(2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.76f)
                lineToRelative(-2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.65f, 0.76f)
                lineToRelative(1f, 0.87f)
                horizontalLineTo(11f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(-1f, 0.58f)
                verticalLineToRelative(11.84f)
                lineTo(4f, 15f)
                verticalLineTo(5f)
                lineToRelative(6f, -0.92f)
                close()
                moveTo(12.5f, 16f)
                horizontalLineTo(12f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(12f, 8f)
                verticalLineTo(4f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _SignOut20!!
    }

@Suppress("ObjectPropertyName")
private var _SignOut20: ImageVector? = null
