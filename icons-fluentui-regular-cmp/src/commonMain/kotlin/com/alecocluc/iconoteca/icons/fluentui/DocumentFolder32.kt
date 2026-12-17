package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentFolder32: ImageVector
    get() {
        if (_DocumentFolder32 != null) {
            return _DocumentFolder32!!
        }
        _DocumentFolder32 = ImageVector.Builder(
            name = "DocumentFolder32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.25f, 2f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 5.25f)
                verticalLineToRelative(6f)
                curveToRelative(-1.17f, 0.49f, -2f, 1.65f, -2f, 3f)
                verticalLineTo(25.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 30f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-3.25f)
                curveToRelative(0f, -1.35f, -0.83f, -2.51f, -2f, -3f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -1.35f, -0.83f, -2.51f, -2f, -3f)
                verticalLineTo(19f)
                horizontalLineToRelative(-1.5f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -1.8f, -1.46f, -3.25f, -3.25f, -3.25f)
                horizontalLineToRelative(-12f)
                close()
                moveTo(21.5f, 19f)
                horizontalLineToRelative(-0.57f)
                curveToRelative(-0.33f, 0f, -0.65f, -0.13f, -0.88f, -0.37f)
                lineToRelative(-6.68f, -6.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -2.3f, -0.95f)
                horizontalLineTo(7f)
                verticalLineTo(5.25f)
                curveTo(7f, 4.56f, 7.56f, 4f, 8.25f, 4f)
                horizontalLineToRelative(12f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(19f)
                close()
                moveTo(5f, 14.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(4.82f)
                curveToRelative(0.33f, 0f, 0.65f, 0.13f, 0.88f, 0.37f)
                lineToRelative(6.68f, 6.68f)
                curveToRelative(0.61f, 0.6f, 1.44f, 0.95f, 2.3f, 0.95f)
                horizontalLineToRelative(4.82f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.25f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 25.5f)
                verticalLineTo(14.25f)
                close()
            }
        }.build()
        return _DocumentFolder32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder32: ImageVector? = null
