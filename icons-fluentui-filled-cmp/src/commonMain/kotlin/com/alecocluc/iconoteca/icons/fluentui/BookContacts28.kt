package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookContacts28: ImageVector
    get() {
        if (_BookContacts28 != null) {
            return _BookContacts28!!
        }
        _BookContacts28 = ImageVector.Builder(
            name = "BookContacts28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 8.75f, 2f)
                horizontalLineToRelative(10.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23f, 5.75f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(6.51f)
                curveToRelative(0.13f, 1.12f, 1.08f, 2f, 2.24f, 2f)
                horizontalLineToRelative(13.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(8.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 22.25f)
                verticalLineTo(5.75f)
                close()
                moveTo(16.5f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.99f, -0.8f, -1.78f, -1.77f, -1.78f)
                horizontalLineToRelative(-5.46f)
                curveToRelative(-0.98f, 0f, -1.77f, 0.8f, -1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                curveTo(9.5f, 16.45f, 10.79f, 18f, 14f, 18f)
                reflectiveCurveToRelative(4.5f, -1.57f, 4.5f, -3.13f)
                close()
            }
        }.build()
        return _BookContacts28!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts28: ImageVector? = null
