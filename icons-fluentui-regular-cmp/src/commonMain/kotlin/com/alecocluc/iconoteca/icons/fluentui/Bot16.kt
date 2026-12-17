package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bot16: ImageVector
    get() {
        if (_Bot16 != null) {
            return _Bot16!!
        }
        _Bot16 = ImageVector.Builder(
            name = "Bot16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(2f)
                horizontalLineToRelative(-2f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(3f)
                curveTo(4f, 7.33f, 4.67f, 8f, 5.5f, 8f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(5f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(4f, 11f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.35f)
                curveToRelative(0f, 0.95f, -0.4f, 1.58f, -1.08f, 2f)
                curveToRelative(-0.7f, 0.43f, -1.72f, 0.65f, -2.92f, 0.65f)
                reflectiveCurveToRelative(-2.21f, -0.22f, -2.92f, -0.66f)
                arcTo(2.19f, 2.19f, 0f, false, true, 4f, 11.35f)
                verticalLineTo(11f)
                close()
                moveToRelative(0.5f, -1.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.35f)
                curveToRelative(0f, 1.3f, 0.6f, 2.25f, 1.55f, 2.84f)
                curveToRelative(0.93f, 0.58f, 2.16f, 0.81f, 3.45f, 0.81f)
                arcToRelative(6.6f, 6.6f, 0f, false, false, 3.45f, -0.8f)
                arcTo(3.18f, 3.18f, 0f, false, false, 13f, 11.34f)
                verticalLineTo(11f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(7.25f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(2.25f, 0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Bot16!!
    }

@Suppress("ObjectPropertyName")
private var _Bot16: ImageVector? = null
