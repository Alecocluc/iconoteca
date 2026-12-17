package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Save32: ImageVector
    get() {
        if (_Save32 != null) {
            return _Save32!!
        }
        _Save32 = ImageVector.Builder(
            name = "Save32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(8f)
                arcTo(2.5f, 2.5f, 0f, false, false, 22f, 9.5f)
                verticalLineTo(5.04f)
                curveToRelative(0.5f, 0.1f, 0.96f, 0.33f, 1.32f, 0.7f)
                lineToRelative(2.95f, 2.94f)
                curveToRelative(0.47f, 0.47f, 0.73f, 1.1f, 0.73f, 1.77f)
                verticalLineTo(24.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(18.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7f, 18.5f)
                verticalLineToRelative(8.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -2.45f)
                verticalLineToRelative(-17f)
                close()
                moveTo(9f, 27f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(27f)
                horizontalLineTo(9f)
                close()
                moveTo(20f, 5f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(9f)
                close()
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineTo(10.45f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -1.32f, -3.18f)
                lineToRelative(-2.95f, -2.95f)
                arcTo(4.5f, 4.5f, 0f, false, false, 21.55f, 3f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _Save32!!
    }

@Suppress("ObjectPropertyName")
private var _Save32: ImageVector? = null
