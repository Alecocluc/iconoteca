package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSquare32: ImageVector
    get() {
        if (_PersonSquare32 != null) {
            return _PersonSquare32!!
        }
        _PersonSquare32 = ImageVector.Builder(
            name = "PersonSquare32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 18.43f)
                curveToRelative(0f, 3.64f, -3.13f, 6.07f, -7f, 6.07f)
                reflectiveCurveToRelative(-7f, -2.43f, -7f, -6.07f)
                arcTo(2.43f, 2.43f, 0f, false, true, 11.43f, 16f)
                horizontalLineToRelative(9.14f)
                arcTo(2.43f, 2.43f, 0f, false, true, 23f, 18.43f)
                close()
                moveToRelative(-3.25f, -7.68f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -7.5f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 7.5f, 0f)
                close()
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
        }.build()
        return _PersonSquare32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSquare32: ImageVector? = null
