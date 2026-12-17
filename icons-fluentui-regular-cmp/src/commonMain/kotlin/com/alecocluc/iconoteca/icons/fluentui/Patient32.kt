package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Patient32: ImageVector
    get() {
        if (_Patient32 != null) {
            return _Patient32!!
        }
        _Patient32 = ImageVector.Builder(
            name = "Patient32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 14f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(-6f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
                moveTo(5f, 5.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-21f)
                close()
                moveTo(8.5f, 4f)
                curveTo(7.67f, 4f, 7f, 4.67f, 7f, 5.5f)
                verticalLineTo(20f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-15f)
                close()
                moveTo(7f, 26.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(22f)
                horizontalLineTo(7f)
                verticalLineToRelative(4.5f)
                close()
                moveTo(20f, 17f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Patient32!!
    }

@Suppress("ObjectPropertyName")
private var _Patient32: ImageVector? = null
