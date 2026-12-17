package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CardUiPortraitFlip20: ImageVector
    get() {
        if (_CardUiPortraitFlip20 != null) {
            return _CardUiPortraitFlip20!!
        }
        _CardUiPortraitFlip20 = ImageVector.Builder(
            name = "CardUiPortraitFlip20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 4.5f)
                verticalLineTo(8f)
                curveToRelative(0.38f, 0f, 0.73f, 0.14f, 1f, 0.38f)
                verticalLineTo(4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3.88f)
                arcTo(1.5f, 1.5f, 0f, false, true, 16f, 8f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(16f, 13.69f)
                curveToRelative(-0.31f, 0.16f, -0.65f, 0.3f, -1f, 0.44f)
                verticalLineToRelative(1.37f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 15.5f)
                verticalLineToRelative(-1.37f)
                arcToRelative(11.1f, 11.1f, 0f, false, true, -1f, -0.44f)
                verticalLineToRelative(1.81f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 18f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-1.81f)
                close()
                moveTo(7.5f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(7f, 9.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(1.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                curveToRelative(0.27f, 0.28f, 0.6f, 0.59f, 1f, 0.9f)
                curveToRelative(1.4f, 1.06f, 3.64f, 2.1f, 7f, 2.1f)
                reflectiveCurveToRelative(5.6f, -1.04f, 7f, -2.1f)
                curveToRelative(0.4f, -0.31f, 0.73f, -0.62f, 1f, -0.9f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.55f)
                curveToRelative(-0.27f, 0.32f, -0.65f, 0.71f, -1.17f, 1.1f)
                curveToRelative(-1.22f, 0.94f, -3.24f, 1.9f, -6.38f, 1.9f)
                curveToRelative(-3.14f, 0f, -5.16f, -0.96f, -6.38f, -1.9f)
                curveToRelative(-0.52f, -0.39f, -0.9f, -0.78f, -1.17f, -1.1f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(1.5f)
                close()
            }
        }.build()
        return _CardUiPortraitFlip20!!
    }

@Suppress("ObjectPropertyName")
private var _CardUiPortraitFlip20: ImageVector? = null
