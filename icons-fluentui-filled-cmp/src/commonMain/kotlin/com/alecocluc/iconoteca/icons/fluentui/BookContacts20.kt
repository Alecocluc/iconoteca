package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookContacts20: ImageVector
    get() {
        if (_BookContacts20 != null) {
            return _BookContacts20!!
        }
        _BookContacts20 = ImageVector.Builder(
            name = "BookContacts20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4f, 11f)
                curveToRelative(-2.14f, 0f, -3f, -0.94f, -3f, -1.88f)
                curveTo(7f, 10.5f, 7.58f, 10f, 8.29f, 10f)
                horizontalLineToRelative(3.42f)
                curveToRelative(0.71f, 0f, 1.29f, 0.5f, 1.29f, 1.13f)
                curveToRelative(0f, 0.93f, -0.86f, 1.87f, -3f, 1.87f)
                close()
                moveToRelative(1.5f, -5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _BookContacts20!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts20: ImageVector? = null
