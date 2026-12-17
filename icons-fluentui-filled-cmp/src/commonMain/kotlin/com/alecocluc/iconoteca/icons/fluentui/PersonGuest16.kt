package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonGuest16: ImageVector
    get() {
        if (_PersonGuest16 != null) {
            return _PersonGuest16!!
        }
        _PersonGuest16 = ImageVector.Builder(
            name = "PersonGuest16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-6f, 7f)
                arcToRelative(3f, 3f, 0f, false, false, 0.17f, 1f)
                horizontalLineTo(7f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineTo(7f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(3.5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(7f, 1.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.64f, 3.52f)
                arcTo(3f, 3f, 0f, false, false, 7.18f, 7f)
                lineTo(7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
            }
        }.build()
        return _PersonGuest16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonGuest16: ImageVector? = null
