package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoard32: ImageVector
    get() {
        if (_PersonBoard32 != null) {
            return _PersonBoard32!!
        }
        _PersonBoard32 = ImageVector.Builder(
            name = "PersonBoard32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 25f)
                horizontalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-13f)
                arcTo(4.5f, 4.5f, 0f, false, false, 20.5f, 3f)
                horizontalLineToRelative(-13f)
                close()
                moveToRelative(2.13f, 12f)
                horizontalLineToRelative(8.74f)
                curveToRelative(1.18f, 0f, 2.13f, 0.95f, 2.13f, 2.13f)
                curveToRelative(0f, 1.56f, -0.89f, 2.7f, -2.12f, 3.4f)
                curveToRelative(-1.2f, 0.67f, -2.76f, 0.97f, -4.38f, 0.97f)
                reflectiveCurveToRelative(-3.19f, -0.3f, -4.38f, -0.98f)
                arcToRelative(3.84f, 3.84f, 0f, false, true, -2.12f, -3.4f)
                curveToRelative(0f, -1.17f, 0.95f, -2.12f, 2.13f, -2.12f)
                close()
                moveToRelative(0.87f, -5.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(0.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.75f, -2f)
                horizontalLineTo(21.5f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                verticalLineTo(7.25f)
                curveToRelative(1.2f, 0.81f, 2f, 2.19f, 2f, 3.75f)
                verticalLineToRelative(10.5f)
                arcToRelative(7f, 7f, 0f, false, true, -7f, 7f)
                horizontalLineTo(11f)
                close()
            }
        }.build()
        return _PersonBoard32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoard32: ImageVector? = null
