package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Share16: ImageVector
    get() {
        if (_Share16 != null) {
            return _Share16!!
        }
        _Share16 = ImageVector.Builder(
            name = "Share16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(3.28f, -0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, 0.06f)
                lineToRelative(4.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.78f)
                lineToRelative(-4.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.81f, -0.39f)
                verticalLineTo(7.03f)
                curveToRelative(-2.23f, 0.23f, -3.62f, 1.97f, -4.4f, 3.4f)
                lineToRelative(-0.15f, 0.3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 10.5f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, 1.54f, -5.3f)
                arcToRelative(5.35f, 5.35f, 0f, false, true, 3.96f, -2.18f)
                verticalLineTo(1.5f)
                curveToRelative(0f, -0.2f, 0.1f, -0.37f, 0.28f, -0.45f)
                close()
                moveToRelative(0.72f, 2.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -3.66f, 1.8f)
                arcToRelative(6.68f, 6.68f, 0f, false, false, -1.15f, 2.68f)
                arcTo(6.07f, 6.07f, 0f, false, true, 11f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.98f)
                lineTo(14.69f, 5f)
                lineTo(11.5f, 2.52f)
                verticalLineToRelative(0.98f)
                close()
            }
        }.build()
        return _Share16!!
    }

@Suppress("ObjectPropertyName")
private var _Share16: ImageVector? = null
