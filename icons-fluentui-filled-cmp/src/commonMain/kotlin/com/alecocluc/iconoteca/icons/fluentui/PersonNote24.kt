package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonNote24: ImageVector
    get() {
        if (_PersonNote24 != null) {
            return _PersonNote24!!
        }
        _PersonNote24 = ImageVector.Builder(
            name = "PersonNote24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 15f)
                arcToRelative(3f, 3f, 0f, false, true, 0.17f, -1f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(4.06f, 20.92f, 6.58f, 22f, 10f, 22f)
                curveToRelative(0.4f, 0f, 0.78f, -0.01f, 1.16f, -0.04f)
                arcTo(3f, 3f, 0f, false, true, 11f, 21f)
                verticalLineToRelative(-6f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(2f, 13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(2.5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PersonNote24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonNote24: ImageVector? = null
