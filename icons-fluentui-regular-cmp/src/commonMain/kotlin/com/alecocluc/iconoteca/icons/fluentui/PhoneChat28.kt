package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhoneChat28: ImageVector
    get() {
        if (_PhoneChat28 != null) {
            return _PhoneChat28!!
        }
        _PhoneChat28 = ImageVector.Builder(
            name = "PhoneChat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 9.75f, 2f)
                horizontalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21f, 4.75f)
                verticalLineToRelative(8.27f)
                arcToRelative(7.63f, 7.63f, 0f, false, false, -1.5f, 0.05f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-8.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(3.77f)
                lineToRelative(-0.44f, 1.5f)
                horizontalLineTo(9.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7f, 23.25f)
                verticalLineTo(4.75f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.65f, 5.69f)
                lineToRelative(-2.71f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.62f)
                lineToRelative(0.8f, -2.71f)
                arcTo(6.5f, 6.5f, 0f, true, true, 27f, 20.5f)
                close()
                moveTo(18f, 19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PhoneChat28!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneChat28: ImageVector? = null
