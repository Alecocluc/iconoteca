package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Clover28: ImageVector
    get() {
        if (_Clover28 != null) {
            return _Clover28!!
        }
        _Clover28 = ImageVector.Builder(
            name = "Clover28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 2f)
                arcToRelative(5.75f, 5.75f, 0f, true, false, 0f, 11.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 7.75f, 2f)
                close()
                moveTo(3.5f, 7.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 8.5f, 0f)
                verticalLineTo(12f)
                horizontalLineTo(7.75f)
                arcTo(4.25f, 4.25f, 0f, false, true, 3.5f, 7.75f)
                close()
                moveTo(7.75f, 26f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 0f, -11.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 7.75f, 26f)
                close()
                moveTo(3.5f, 20.25f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 8.5f, 0f)
                verticalLineTo(16f)
                horizontalLineTo(7.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.25f, 4.25f)
                close()
                moveTo(26f, 7.75f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -11.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 26f, 7.75f)
                close()
                moveTo(20.25f, 3.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, 8.5f)
                horizontalLineTo(16f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -2.35f, 1.9f, -4.25f, 4.25f, -4.25f)
                close()
                moveToRelative(0f, 22.5f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 0f, -11.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 20.25f, 26f)
                close()
                moveToRelative(4.25f, -5.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -8.5f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(4.25f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                close()
            }
        }.build()
        return _Clover28!!
    }

@Suppress("ObjectPropertyName")
private var _Clover28: ImageVector? = null
