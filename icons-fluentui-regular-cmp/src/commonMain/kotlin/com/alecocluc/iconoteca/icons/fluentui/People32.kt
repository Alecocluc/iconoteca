package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.People32: ImageVector
    get() {
        if (_People32 != null) {
            return _People32!!
        }
        _People32 = ImageVector.Builder(
            name = "People32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 10.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(10.5f, 5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveTo(21f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(2f, 21f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.23f)
                arcToRelative(2.76f, 2.76f, 0f, false, true, -0.02f, 0.27f)
                arcToRelative(5.56f, 5.56f, 0f, false, true, -1.13f, 2.7f)
                curveToRelative(-1.17f, 1.51f, -3.37f, 2.8f, -7.35f, 2.8f)
                curveToRelative(-3.98f, 0f, -6.18f, -1.29f, -7.35f, -2.8f)
                arcTo(5.56f, 5.56f, 0f, false, true, 2f, 21.24f)
                verticalLineTo(21f)
                close()
                moveToRelative(2f, 0.18f)
                verticalLineToRelative(0.11f)
                lineToRelative(0.09f, 0.4f)
                curveToRelative(0.09f, 0.35f, 0.27f, 0.82f, 0.64f, 1.29f)
                curveToRelative(0.7f, 0.9f, 2.25f, 2.02f, 5.77f, 2.02f)
                curveToRelative(3.52f, 0f, 5.07f, -1.12f, 5.77f, -2.02f)
                arcToRelative(3.56f, 3.56f, 0f, false, false, 0.73f, -1.79f)
                verticalLineTo(21f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.18f)
                close()
                moveToRelative(15.48f, 3.31f)
                curveToRelative(0.93f, 0.32f, 2.08f, 0.51f, 3.52f, 0.51f)
                curveToRelative(3.2f, 0f, 5.02f, -0.95f, 6.01f, -2.12f)
                arcToRelative(4.26f, 4.26f, 0f, false, false, 0.99f, -2.36f)
                verticalLineTo(20.46f)
                curveTo(30f, 19.1f, 28.9f, 18f, 27.54f, 18f)
                horizontalLineToRelative(-8.19f)
                curveToRelative(0.5f, 0.56f, 0.86f, 1.24f, 1.04f, 2f)
                horizontalLineToRelative(7.15f)
                curveToRelative(0.25f, 0f, 0.45f, 0.2f, 0.46f, 0.45f)
                verticalLineToRelative(0.04f)
                lineToRelative(-0.06f, 0.25f)
                curveToRelative(-0.06f, 0.22f, -0.19f, 0.53f, -0.45f, 0.84f)
                curveToRelative(-0.51f, 0.6f, -1.7f, 1.42f, -4.49f, 1.42f)
                arcToRelative(9.21f, 9.21f, 0f, false, true, -2.72f, -0.35f)
                arcToRelative(7.04f, 7.04f, 0f, false, true, -0.8f, 1.84f)
                close()
            }
        }.build()
        return _People32!!
    }

@Suppress("ObjectPropertyName")
private var _People32: ImageVector? = null
