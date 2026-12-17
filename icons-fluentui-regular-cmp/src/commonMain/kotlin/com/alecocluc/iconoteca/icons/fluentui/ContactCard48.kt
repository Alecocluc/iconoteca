package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ContactCard48: ImageVector
    get() {
        if (_ContactCard48 != null) {
            return _ContactCard48!!
        }
        _ContactCard48 = ImageVector.Builder(
            name = "ContactCard48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 20f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-8f, 6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                reflectiveCurveToRelative(0f, 4f, -5f, 4f)
                reflectiveCurveToRelative(-5f, -4f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(14f, -6.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(26.25f, 26f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(4f, 12.25f)
                curveTo(4f, 9.9f, 5.9f, 8f, 8.25f, 8f)
                horizontalLineToRelative(31.5f)
                curveTo(42.1f, 8f, 44f, 9.9f, 44f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(44f, 38.1f, 42.1f, 40f, 39.75f, 40f)
                horizontalLineTo(8.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 4f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(4.25f, -1.75f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(31.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-23.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.25f)
                close()
            }
        }.build()
        return _ContactCard48!!
    }

@Suppress("ObjectPropertyName")
private var _ContactCard48: ImageVector? = null
