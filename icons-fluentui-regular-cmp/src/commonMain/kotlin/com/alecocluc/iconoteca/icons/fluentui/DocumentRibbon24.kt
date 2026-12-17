package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentRibbon24: ImageVector
    get() {
        if (_DocumentRibbon24 != null) {
            return _DocumentRibbon24!!
        }
        _DocumentRibbon24 = ImageVector.Builder(
            name = "DocumentRibbon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.5f, 20f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(9f)
                verticalLineTo(22f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.83f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(13.6f, 2.6f)
                curveToRelative(-0.37f, -0.37f, -0.9f, -0.59f, -1.42f, -0.59f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7.26f)
                arcTo(4.5f, 4.5f, 0f, false, true, 5.5f, 11f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(-5f, -15.38f)
                lineToRelative(3.88f, 3.88f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.62f)
                close()
                moveTo(9f, 15.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(-6f, 3.74f)
                verticalLineToRelative(3.05f)
                curveToRelative(0f, 0.63f, 0.76f, 0.95f, 1.21f, 0.5f)
                lineTo(5.5f, 21.5f)
                lineToRelative(1.29f, 1.3f)
                arcTo(0.71f, 0.71f, 0f, false, false, 8f, 22.28f)
                verticalLineToRelative(-3.05f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _DocumentRibbon24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentRibbon24: ImageVector? = null
