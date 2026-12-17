package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhonePageHeader24: ImageVector
    get() {
        if (_PhonePageHeader24 != null) {
            return _PhonePageHeader24!!
        }
        _PhonePageHeader24 = ImageVector.Builder(
            name = "PhonePageHeader24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6f)
                verticalLineToRelative(13.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 22f, 6f, 21f, 6f, 19.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(-2.25f, -4f)
                curveTo(16.99f, 2f, 18f, 3f, 18f, 4.25f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.75f)
                curveTo(6f, 3.01f, 7f, 2f, 8.25f, 2f)
                horizontalLineToRelative(7.5f)
                close()
            }
        }.build()
        return _PhonePageHeader24!!
    }

@Suppress("ObjectPropertyName")
private var _PhonePageHeader24: ImageVector? = null
