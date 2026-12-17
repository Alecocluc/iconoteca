package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Speaker048: ImageVector
    get() {
        if (_Speaker048 != null) {
            return _Speaker048!!
        }
        _Speaker048 = ImageVector.Builder(
            name = "Speaker048",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.08f, 6.42f)
                arcTo(1.75f, 1.75f, 0f, false, true, 28f, 7.72f)
                verticalLineToRelative(32.56f)
                curveToRelative(0f, 1.51f, -1.8f, 2.31f, -2.92f, 1.3f)
                lineToRelative(-8.2f, -7.36f)
                curveToRelative(-0.88f, -0.79f, -2f, -1.22f, -3.18f, -1.22f)
                horizontalLineTo(9f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -5.25f, -5.25f)
                verticalLineToRelative(-7.5f)
                curveTo(3.75f, 17.35f, 6.1f, 15f, 9f, 15f)
                horizontalLineToRelative(4.7f)
                curveToRelative(1.17f, 0f, 2.3f, -0.43f, 3.18f, -1.21f)
                lineToRelative(8.2f, -7.37f)
                close()
                moveToRelative(0.42f, 2.98f)
                lineToRelative(-6.95f, 6.25f)
                arcToRelative(7.25f, 7.25f, 0f, false, true, -4.85f, 1.85f)
                horizontalLineTo(9f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(7.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 9f, 30.5f)
                horizontalLineToRelative(4.7f)
                curveToRelative(1.79f, 0f, 3.51f, 0.66f, 4.85f, 1.86f)
                lineToRelative(6.95f, 6.24f)
                verticalLineTo(9.4f)
                close()
            }
        }.build()
        return _Speaker048!!
    }

@Suppress("ObjectPropertyName")
private var _Speaker048: ImageVector? = null
