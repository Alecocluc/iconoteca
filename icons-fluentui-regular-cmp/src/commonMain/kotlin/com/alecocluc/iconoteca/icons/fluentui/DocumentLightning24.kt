package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLightning24: ImageVector
    get() {
        if (_DocumentLightning24 != null) {
            return _DocumentLightning24!!
        }
        _DocumentLightning24 = ImageVector.Builder(
            name = "DocumentLightning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7.03f)
                curveToRelative(0.1f, -0.02f, 0.2f, -0.03f, 0.32f, -0.03f)
                horizontalLineTo(5.5f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(6f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(8.29f)
                lineTo(6.97f, 22f)
                horizontalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(9.83f)
                arcToRelative(2f, 2f, 0f, false, false, -0.59f, -1.42f)
                lineTo(13.6f, 2.6f)
                arcTo(2f, 2f, 0f, false, false, 12.17f, 2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(11.38f, 6.5f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.62f)
                lineToRelative(3.88f, 3.88f)
                close()
                moveTo(4.32f, 12f)
                horizontalLineToRelative(4.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.43f, 0.75f)
                lineTo(7.75f, 16f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.64f, 0f, 0.99f, 0.76f, 0.56f, 1.24f)
                lineTo(5f, 22.75f)
                curveToRelative(-0.5f, 0.58f, -1.45f, 0.09f, -1.26f, -0.66f)
                lineTo(4.5f, 19f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.71f)
                lineToRelative(2.82f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.29f)
                close()
            }
        }.build()
        return _DocumentLightning24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLightning24: ImageVector? = null
