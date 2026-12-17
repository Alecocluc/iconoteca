package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Shield12: ImageVector
    get() {
        if (_Shield12 != null) {
            return _Shield12!!
        }
        _Shield12 = ImageVector.Builder(
            name = "Shield12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.01f, 10.99f)
                curveToRelative(-0.05f, 0f, -0.1f, 0f, -0.16f, -0.03f)
                curveToRelative(-4.43f, -1.47f, -4.37f, -4.84f, -4.34f, -7.29f)
                verticalLineToRelative(-0.68f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                curveToRelative(0.02f, 0f, 2.31f, -0.02f, 3.63f, -1.35f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, 0.71f, 0f)
                curveTo(7.7f, 2.47f, 9.97f, 2.49f, 10f, 2.49f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.68f)
                curveToRelative(0.04f, 2.45f, 0.1f, 5.81f, -4.34f, 7.3f)
                arcTo(0.42f, 0.42f, 0f, false, true, 6f, 11f)
                lineToRelative(0.02f, -0.01f)
                close()
                moveToRelative(-3.5f, -7.52f)
                verticalLineToRelative(0.22f)
                curveToRelative(-0.03f, 2.35f, -0.08f, 5f, 3.5f, 6.28f)
                curveTo(9.6f, 8.7f, 9.55f, 6.04f, 9.51f, 3.69f)
                verticalLineToRelative(-0.22f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, -3.5f, -1.3f)
                arcToRelative(6.72f, 6.72f, 0f, false, true, -3.5f, 1.3f)
                close()
            }
        }.build()
        return _Shield12!!
    }

@Suppress("ObjectPropertyName")
private var _Shield12: ImageVector? = null
