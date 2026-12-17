package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Globe16: ImageVector
    get() {
        if (_Globe16 != null) {
            return _Globe16!!
        }
        _Globe16 = ImageVector.Builder(
            name = "Globe16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 8f)
                curveToRelative(0f, -0.7f, 0.04f, -1.38f, 0.12f, -2f)
                horizontalLineToRelative(3.76f)
                arcToRelative(15.73f, 15.73f, 0f, false, true, 0f, 4f)
                horizontalLineTo(6.12f)
                curveTo(6.04f, 9.38f, 6f, 8.7f, 6f, 8f)
                close()
                moveToRelative(-0.88f, 2f)
                arcToRelative(16.83f, 16.83f, 0f, false, true, 0f, -4f)
                horizontalLineTo(2.34f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 0f, 4f)
                horizontalLineToRelative(2.78f)
                close()
                moveTo(2.8f, 11f)
                horizontalLineToRelative(2.47f)
                curveToRelative(0.13f, 0.66f, 0.3f, 1.25f, 0.5f, 1.78f)
                curveToRelative(0.13f, 0.35f, 0.28f, 0.67f, 0.45f, 0.95f)
                arcTo(6.02f, 6.02f, 0f, false, true, 2.8f, 11f)
                close()
                moveToRelative(3.5f, 0f)
                horizontalLineToRelative(3.4f)
                curveToRelative(-0.1f, 0.53f, -0.24f, 1f, -0.4f, 1.42f)
                curveToRelative(-0.21f, 0.55f, -0.45f, 0.97f, -0.7f, 1.23f)
                curveToRelative(-0.24f, 0.27f, -0.44f, 0.35f, -0.6f, 0.35f)
                curveToRelative(-0.16f, 0f, -0.36f, -0.08f, -0.6f, -0.35f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, -0.7f, -1.23f)
                curveToRelative(-0.16f, -0.42f, -0.3f, -0.9f, -0.4f, -1.42f)
                close()
                moveToRelative(4.43f, 0f)
                curveToRelative(-0.13f, 0.66f, -0.3f, 1.25f, -0.5f, 1.78f)
                curveToRelative(-0.13f, 0.35f, -0.28f, 0.67f, -0.45f, 0.95f)
                arcTo(6.02f, 6.02f, 0f, false, false, 13.2f, 11f)
                horizontalLineToRelative(-2.47f)
                close()
                moveToRelative(2.93f, -1f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 0f, -4f)
                horizontalLineToRelative(-2.78f)
                arcToRelative(16.82f, 16.82f, 0f, false, true, 0f, 4f)
                horizontalLineToRelative(2.78f)
                close()
                moveTo(9.3f, 3.58f)
                curveToRelative(0.16f, 0.42f, 0.3f, 0.9f, 0.4f, 1.42f)
                horizontalLineTo(6.3f)
                curveToRelative(0.1f, -0.53f, 0.24f, -1f, 0.4f, -1.42f)
                curveToRelative(0.21f, -0.55f, 0.45f, -0.97f, 0.7f, -1.23f)
                curveToRelative(0.24f, -0.27f, 0.44f, -0.35f, 0.6f, -0.35f)
                curveToRelative(0.16f, 0f, 0.36f, 0.08f, 0.6f, 0.35f)
                curveToRelative(0.25f, 0.26f, 0.49f, 0.68f, 0.7f, 1.23f)
                close()
                moveTo(10.73f, 5f)
                horizontalLineToRelative(2.47f)
                arcToRelative(6.02f, 6.02f, 0f, false, false, -3.42f, -2.73f)
                curveToRelative(0.17f, 0.28f, 0.32f, 0.6f, 0.45f, 0.95f)
                curveToRelative(0.2f, 0.53f, 0.37f, 1.12f, 0.5f, 1.78f)
                close()
                moveTo(2.8f, 5f)
                horizontalLineToRelative(2.47f)
                curveToRelative(0.13f, -0.66f, 0.3f, -1.25f, 0.5f, -1.78f)
                curveToRelative(0.13f, -0.34f, 0.28f, -0.67f, 0.45f, -0.95f)
                arcTo(6.02f, 6.02f, 0f, false, false, 2.8f, 5f)
                close()
            }
        }.build()
        return _Globe16!!
    }

@Suppress("ObjectPropertyName")
private var _Globe16: ImageVector? = null
