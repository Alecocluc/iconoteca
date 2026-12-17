package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Share32: ImageVector
    get() {
        if (_Share32 != null) {
            return _Share32!!
        }
        _Share32 = ImageVector.Builder(
            name = "Share32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineTo(14f)
                close()
                moveToRelative(5.58f, -0.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.07f, 0.14f)
                lineToRelative(10f, 8.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.52f)
                lineToRelative(-10f, 8.5f)
                arcTo(1f, 1f, 0f, false, true, 19f, 20f)
                verticalLineToRelative(-3.96f)
                curveToRelative(-3.2f, 0.26f, -5.64f, 1.72f, -7.34f, 3.21f)
                arcToRelative(15.6f, 15.6f, 0f, false, false, -2.76f, 3.2f)
                lineToRelative(-0.03f, 0.04f)
                arcTo(1f, 1f, 0f, false, true, 7f, 22.05f)
                verticalLineToRelative(-0.67f)
                arcToRelative(19.98f, 19.98f, 0f, false, true, 1.39f, -6.75f)
                arcToRelative(12.43f, 12.43f, 0f, false, true, 3.85f, -5.23f)
                arcTo(12f, 12f, 0f, false, true, 19f, 7.03f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.58f, -0.9f)
                close()
            }
        }.build()
        return _Share32!!
    }

@Suppress("ObjectPropertyName")
private var _Share32: ImageVector? = null
