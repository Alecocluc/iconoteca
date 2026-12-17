package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookContacts48: ImageVector
    get() {
        if (_BookContacts48 != null) {
            return _BookContacts48!!
        }
        _BookContacts48 = ImageVector.Builder(
            name = "BookContacts48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(33.75f, 4f)
                curveTo(37.2f, 4f, 40f, 6.8f, 40f, 10.25f)
                verticalLineToRelative(26f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(10.58f)
                curveToRelative(0.34f, 1.71f, 1.86f, 3f, 3.67f, 3f)
                horizontalLineToRelative(24.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-24.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 37.75f)
                verticalLineToRelative(-27.5f)
                curveTo(8f, 6.8f, 10.8f, 4f, 14.25f, 4f)
                horizontalLineToRelative(19.5f)
                close()
                moveToRelative(-19.5f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(36f)
                horizontalLineToRelative(27f)
                verticalLineTo(10.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-19.5f)
                close()
                moveTo(29f, 22f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.49f, -2.5f, 5.5f, -8f, 5.5f)
                reflectiveCurveToRelative(-8f, -3.01f, -8f, -5.5f)
                verticalLineTo(25f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10f)
                close()
                moveToRelative(-5f, -11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
            }
        }.build()
        return _BookContacts48!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts48: ImageVector? = null
