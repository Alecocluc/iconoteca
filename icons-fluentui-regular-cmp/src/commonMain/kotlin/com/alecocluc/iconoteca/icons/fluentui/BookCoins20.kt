package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookCoins20: ImageVector
    get() {
        if (_BookCoins20 != null) {
            return _BookCoins20!!
        }
        _BookCoins20 = ImageVector.Builder(
            name = "BookCoins20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(15f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                close()
                moveToRelative(-8f, 7.25f)
                curveToRelative(0f, -0.08f, 0.01f, -0.15f, 0.03f, -0.22f)
                lineToRelative(0.45f, 0.3f)
                arcToRelative(5.1f, 5.1f, 0f, false, false, 5.49f, -0.3f)
                curveToRelative(0.02f, 0.07f, 0.03f, 0.14f, 0.03f, 0.22f)
                curveToRelative(0f, 0.3f, -0.18f, 0.55f, -0.33f, 0.71f)
                curveToRelative(-0.17f, 0.18f, -0.4f, 0.36f, -0.65f, 0.5f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, -4.04f, 0f)
                arcToRelative(2.8f, 2.8f, 0f, false, true, -0.65f, -0.5f)
                arcToRelative(1.1f, 1.1f, 0f, false, true, -0.33f, -0.71f)
                close()
                moveToRelative(0.03f, -2.22f)
                arcToRelative(0.79f, 0.79f, 0f, false, false, -0.03f, 0.22f)
                curveToRelative(0f, 0.3f, 0.18f, 0.55f, 0.33f, 0.71f)
                curveToRelative(0.17f, 0.18f, 0.4f, 0.36f, 0.65f, 0.5f)
                arcToRelative(4.1f, 4.1f, 0f, false, false, 4.04f, 0f)
                curveToRelative(0.26f, -0.14f, 0.48f, -0.32f, 0.65f, -0.5f)
                curveToRelative(0.15f, -0.16f, 0.33f, -0.41f, 0.33f, -0.71f)
                arcToRelative(0.79f, 0.79f, 0f, false, false, -0.03f, -0.22f)
                lineToRelative(-0.45f, 0.3f)
                arcToRelative(5.1f, 5.1f, 0f, false, true, -5.49f, -0.3f)
                close()
                moveTo(8f, 7f)
                curveToRelative(0f, -0.21f, 0.13f, -0.45f, 0.48f, -0.66f)
                curveToRelative(0.36f, -0.2f, 0.9f, -0.34f, 1.52f, -0.34f)
                curveToRelative(0.63f, 0f, 1.16f, 0.14f, 1.52f, 0.34f)
                curveToRelative(0.35f, 0.21f, 0.48f, 0.45f, 0.48f, 0.66f)
                curveToRelative(0f, 0.21f, -0.13f, 0.45f, -0.48f, 0.66f)
                curveToRelative(-0.36f, 0.2f, -0.9f, 0.34f, -1.52f, 0.34f)
                arcToRelative(3.1f, 3.1f, 0f, false, true, -1.52f, -0.34f)
                curveTo(8.13f, 7.45f, 8f, 7.2f, 8f, 7f)
                close()
                moveToRelative(2f, -2f)
                curveToRelative(-0.76f, 0f, -1.47f, 0.16f, -2.02f, 0.48f)
                curveTo(7.43f, 5.8f, 7f, 6.31f, 7f, 7f)
                curveToRelative(0f, 0.69f, 0.43f, 1.2f, 0.98f, 1.52f)
                curveToRelative(0.55f, 0.32f, 1.26f, 0.48f, 2.02f, 0.48f)
                reflectiveCurveToRelative(1.47f, -0.16f, 2.02f, -0.48f)
                curveToRelative(0.55f, -0.32f, 0.98f, -0.83f, 0.98f, -1.52f)
                curveToRelative(0f, -0.69f, -0.43f, -1.2f, -0.98f, -1.52f)
                arcTo(4.08f, 4.08f, 0f, false, false, 10f, 5f)
                close()
            }
        }.build()
        return _BookCoins20!!
    }

@Suppress("ObjectPropertyName")
private var _BookCoins20: ImageVector? = null
