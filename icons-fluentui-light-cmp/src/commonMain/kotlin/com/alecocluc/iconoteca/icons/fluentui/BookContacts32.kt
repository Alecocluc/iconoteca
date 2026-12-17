package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.BookContacts32: ImageVector
    get() {
        if (_BookContacts32 != null) {
            return _BookContacts32!!
        }
        _BookContacts32 = ImageVector.Builder(
            name = "BookContacts32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 2f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(14f)
                close()
                moveTo(9f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(19f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(9f)
                close()
                moveToRelative(10.45f, 12f)
                curveToRelative(1.13f, 0f, 2.05f, 0.92f, 2.05f, 2.04f)
                verticalLineToRelative(0.21f)
                curveToRelative(0f, 1.87f, -1.57f, 3.75f, -5.5f, 3.75f)
                curveToRelative(-3.93f, 0f, -5.5f, -1.88f, -5.5f, -3.75f)
                verticalLineToRelative(-0.2f)
                curveToRelative(0f, -1.13f, 0.92f, -2.05f, 2.05f, -2.05f)
                horizontalLineToRelative(6.9f)
                close()
                moveTo(16f, 7.5f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _BookContacts32!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts32: ImageVector? = null
