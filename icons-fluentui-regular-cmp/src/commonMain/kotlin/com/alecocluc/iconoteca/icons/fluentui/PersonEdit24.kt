package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonEdit24: ImageVector
    get() {
        if (_PersonEdit24 != null) {
            return _PersonEdit24!!
        }
        _PersonEdit24 = ImageVector.Builder(
            name = "PersonEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.86f, 15.5f)
                lineToRelative(1.5f, -1.5f)
                horizontalLineTo(6.26f)
                curveTo(5f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveToRelative(1.4f, 1.64f, 3.44f, 2.53f, 6.1f, 2.7f)
                curveToRelative(0f, -0.17f, 0.02f, -0.36f, 0.06f, -0.55f)
                lineToRelative(0.23f, -0.93f)
                curveToRelative(-2.37f, -0.12f, -4.1f, -0.85f, -5.25f, -2.2f)
                curveToRelative(-0.34f, -0.4f, -0.54f, -0.92f, -0.54f, -1.45f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(8.6f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(7.1f, 9.17f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _PersonEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonEdit24: ImageVector? = null
