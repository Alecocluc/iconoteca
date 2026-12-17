package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Script20: ImageVector
    get() {
        if (_Script20 != null) {
            return _Script20!!
        }
        _Script20 = ImageVector.Builder(
            name = "Script20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.56f, 2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.1f)
                curveToRelative(0f, 1.1f, 0.9f, 1.9f, 2f, 1.9f)
                reflectiveCurveToRelative(1.99f, -0.79f, 2f, -1.88f)
                verticalLineTo(4.37f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, -2.32f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.44f, -0.05f)
                close()
                moveToRelative(-5.88f, 16f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.68f, -1.9f)
                verticalLineTo(14f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.19f)
                arcTo(2.32f, 2.32f, 0f, false, false, 3.38f, 18f)
                horizontalLineToRelative(7.3f)
                close()
                moveTo(18f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(2f)
                close()
            }
        }.build()
        return _Script20!!
    }

@Suppress("ObjectPropertyName")
private var _Script20: ImageVector? = null
