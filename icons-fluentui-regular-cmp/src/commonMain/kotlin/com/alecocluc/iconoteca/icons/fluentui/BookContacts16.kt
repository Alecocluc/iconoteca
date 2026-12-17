package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookContacts16: ImageVector
    get() {
        if (_BookContacts16 != null) {
            return _BookContacts16!!
        }
        _BookContacts16 = ImageVector.Builder(
            name = "BookContacts16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveTo(5f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(8f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(4.3f, 5f)
                curveToRelative(0.66f, 0f, 1.2f, 0.54f, 1.2f, 1.2f)
                curveToRelative(0f, 0.83f, -0.78f, 1.8f, -2.5f, 1.8f)
                reflectiveCurveToRelative(-2.5f, -0.97f, -2.5f, -1.8f)
                curveToRelative(0f, -0.66f, 0.54f, -1.2f, 1.2f, -1.2f)
                horizontalLineToRelative(2.6f)
                close()
                moveTo(8f, 3.5f)
                arcTo(1.25f, 1.25f, 0f, true, true, 8f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _BookContacts16!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts16: ImageVector? = null
