package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Teddy20: ImageVector
    get() {
        if (_Teddy20 != null) {
            return _Teddy20!!
        }
        _Teddy20 = ImageVector.Builder(
            name = "Teddy20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.4f, 2.8f)
                curveToRelative(-0.26f, 0.69f, -0.4f, 1.43f, -0.4f, 2.2f)
                curveToRelative(0f, 3.63f, 3.17f, 6.5f, 7f, 6.5f)
                reflectiveCurveToRelative(7f, -2.87f, 7f, -6.5f)
                curveToRelative(0f, -0.77f, -0.14f, -1.51f, -0.4f, -2.2f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, -5.31f, -4.19f)
                arcToRelative(7.54f, 7.54f, 0f, false, false, -2.58f, 0f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 6.5f)
                close()
                moveTo(5.5f, 4f)
                curveToRelative(0.97f, 0f, 1.8f, 0.55f, 2.22f, 1.35f)
                arcToRelative(6.92f, 6.92f, 0f, false, false, -3.87f, 3.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 4f)
                close()
                moveToRelative(6.78f, 1.35f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3.87f, 3.03f)
                arcToRelative(6.92f, 6.92f, 0f, false, false, -3.87f, -3.03f)
                close()
                moveTo(10f, 6f)
                curveToRelative(3.35f, 0f, 6f, 2.5f, 6f, 5.5f)
                arcToRelative(5.2f, 5.2f, 0f, false, true, -1.2f, 3.3f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -9.6f, 0f)
                arcTo(5.2f, 5.2f, 0f, false, true, 4f, 11.5f)
                curveTo(4f, 8.5f, 6.65f, 6f, 10f, 6f)
                close()
                moveToRelative(4.06f, 9.55f)
                arcTo(6.27f, 6.27f, 0f, false, true, 10f, 17f)
                curveToRelative(-1.57f, 0f, -3f, -0.55f, -4.06f, -1.45f)
                arcToRelative(4.51f, 4.51f, 0f, false, true, 2.73f, -2.35f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.66f, 0f)
                curveToRelative(1.2f, 0.37f, 2.19f, 1.23f, 2.73f, 2.35f)
                close()
            }
        }.build()
        return _Teddy20!!
    }

@Suppress("ObjectPropertyName")
private var _Teddy20: ImageVector? = null
