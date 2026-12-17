package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fireplace20: ImageVector
    get() {
        if (_Fireplace20 != null) {
            return _Fireplace20!!
        }
        _Fireplace20 = ImageVector.Builder(
            name = "Fireplace20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, 7f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                close()
                moveTo(4f, 9f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(0.62f, -0.62f, 1f, -1.48f, 1f, -2.5f)
                curveToRelative(0f, -1.13f, -0.63f, -1.97f, -1.17f, -2.7f)
                lineToRelative(-0.13f, -0.16f)
                curveToRelative(-0.6f, -0.8f, -1.1f, -1.57f, -1.1f, -2.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.76f, -0.43f)
                curveToRelative(-1.4f, 0.85f, -1.45f, 2.17f, -1.39f, 3f)
                lineToRelative(-0.42f, -0.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(2.23f, 2.23f, 0f, false, false, -0.2f, 0.22f)
                arcTo(4.85f, 4.85f, 0f, false, false, 6.5f, 11.5f)
                curveToRelative(-0.01f, 1.02f, 0.37f, 1.88f, 1f, 2.5f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                close()
                moveToRelative(-1.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-15f)
                close()
            }
        }.build()
        return _Fireplace20!!
    }

@Suppress("ObjectPropertyName")
private var _Fireplace20: ImageVector? = null
