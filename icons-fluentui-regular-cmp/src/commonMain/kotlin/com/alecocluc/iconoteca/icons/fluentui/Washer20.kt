package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Washer20: ImageVector
    get() {
        if (_Washer20 != null) {
            return _Washer20!!
        }
        _Washer20 = ImageVector.Builder(
            name = "Washer20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 7f)
                arcToRelative(4f, 4f, 0f, false, true, 3.92f, 3.21f)
                lineToRelative(0.03f, 0.01f)
                lineToRelative(-0.02f, 0.04f)
                arcTo(4.01f, 4.01f, 0f, false, true, 10f, 15f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(-2.52f, 3.67f)
                curveToRelative(0.67f, -0.3f, 1.54f, -0.43f, 2.64f, -0.16f)
                curveToRelative(1.46f, 0.37f, 2.33f, -0.06f, 2.73f, -0.46f)
                arcToRelative(3f, 3f, 0f, false, false, -5.85f, 0.88f)
                curveToRelative(0.15f, -0.1f, 0.3f, -0.18f, 0.48f, -0.26f)
                close()
                moveTo(7.5f, 5.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(3f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Washer20!!
    }

@Suppress("ObjectPropertyName")
private var _Washer20: ImageVector? = null
